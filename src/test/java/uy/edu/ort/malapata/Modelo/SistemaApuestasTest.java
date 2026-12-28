package uy.edu.ort.malapata.Modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uy.edu.ort.malapata.excepciones.ApuestaException;
import uy.edu.ort.malapata.excepciones.CarreraException;
import uy.edu.ort.malapata.excepciones.JornadaException;

class SistemaApuestasTest {

    private SistemaApuestas sistema;
    private Carrera carrera;
    private Jugador jugador;

    /** Carrera de hoy en estado Estable: Rayo paga 1.5 y Trueno 2.5. */
    @BeforeEach
    void prepararCarreraEstable() throws Exception {
        sistema = new SistemaApuestas();
        sistema.altaJornada(LocalDate.now());
        crear("Gran Premio", "Rayo", "Trueno");
        carrera = sistema.buscarJornada(LocalDate.now()).getCarreras().get(0);
        sistema.abrirCarrera(carrera.getId());
        sistema.asignarDividendo(carrera.getId(), 1, 1.5f);
        sistema.asignarDividendo(carrera.getId(), 2, 2.5f);

        jugador = new Jugador("ana", "clave", "Ana");
        jugador.acreditarSaldo(1000000);
    }

    private void crear(String nombre, String... caballos) throws Exception {
        sistema.crearCarrera(LocalDate.now(), nombre, new ArrayList<>(List.of(caballos)));
    }

    private void apostar(int caballo, String modalidad, float monto) throws ApuestaException {
        sistema.registrarApuesta(jugador, carrera.getId(), caballo, modalidad, monto);
    }

    private void finalizarCon(int ganador) throws CarreraException {
        sistema.cerrarCarrera(carrera.getId());
        sistema.finalizarCarrera(carrera.getId(), ganador);
    }

    /** Apuesta, corre la carrera y comprueba lo descontado y lo pagado. */
    private void comprobarPago(int caballo, String modalidad, float monto, float costo, float premio)
            throws Exception {
        float inicial = jugador.getSaldo();
        apostar(caballo, modalidad, monto);
        assertEquals(inicial - costo, jugador.getSaldo());

        finalizarCon(caballo);
        assertEquals(inicial - costo + premio, jugador.getSaldo());
        assertEquals(premio, jugador.getMontoTotalGanado());
        assertEquals(premio, carrera.getTotalPagado());
    }

    @Test
    void simplePagaMontoPorDividendo() throws Exception {
        comprobarPago(2, "Simple", 100, 100, 250);
    }

    @Test
    void triplePagaElDoble() throws Exception {
        comprobarPago(2, "Triple", 100, 150, 500);
    }

    @Test
    void triplePagaElTripleDesdeCienMilApostados() throws Exception {
        comprobarPago(2, "Triple", 100000, 150000, 750000);
    }

    @Test
    void superPagaElTripleConDividendoMayorADos() throws Exception {
        comprobarPago(2, "Super", 100, 200, 750);
    }

    @Test
    void superPagaElCuadrupleConDividendoHastaDos() throws Exception {
        comprobarPago(1, "Super", 100, 200, 600);
    }

    @Test
    void laApuestaPerdedoraNoCobra() throws Exception {
        apostar(1, "Simple", 100);
        assertEquals(0f, jugador.getMontoTotalGanado());

        finalizarCon(2);
        assertEquals(999900f, jugador.getSaldo());
        assertEquals(0f, jugador.getMontoTotalGanado());
        assertEquals(0f, carrera.getTotalPagado());
    }

    @Test
    void notificaUnaSolaVezAQuienAposto() throws Exception {
        Jugador ajeno = new Jugador("beto", "clave", "Beto");
        apostar(1, "Simple", 100);
        apostar(2, "Simple", 100);
        finalizarCon(2);

        assertEquals(1, jugador.getNotificaciones().size());
        assertTrue(jugador.getNotificaciones().get(0).contains("Trueno"));
        assertTrue(jugador.getNotificaciones().get(0).contains("Cobraste $250"));
        assertTrue(ajeno.getNotificaciones().isEmpty());
    }

    @Test
    void rechazaApuestasInvalidasSinTocarElSaldo() {
        assertThrows(ApuestaException.class, () -> apostar(1, "Simple", 0));
        assertThrows(ApuestaException.class, () -> apostar(1, "Simple", -50));
        assertThrows(ApuestaException.class, () -> apostar(1, "Simple", Float.NaN));
        assertThrows(ApuestaException.class, () -> apostar(1, "Otra", 100));
        assertThrows(ApuestaException.class, () -> apostar(9, "Simple", 100));
        // Super descuenta el doble del monto
        assertThrows(ApuestaException.class, () -> apostar(1, "Super", 600000));

        assertEquals(1000000f, jugador.getSaldo());
        assertTrue(jugador.getApuestas().isEmpty());
        assertEquals(0, carrera.getCantidadApuestas());
    }

    @Test
    void noSeApuestaAUnaCarreraCerrada() throws Exception {
        sistema.cerrarCarrera(carrera.getId());

        assertThrows(ApuestaException.class, () -> apostar(1, "Simple", 100));
    }

    @Test
    void validaLosDatosDeUnaCarreraNueva() {
        assertThrows(CarreraException.class, () -> crear("Un caballo", "Rayo"));
        assertThrows(CarreraException.class, () -> crear("Repetidos", "Rayo", " rayo "));
        assertThrows(CarreraException.class, () -> crear(" ", "Rayo", "Trueno"));
        assertThrows(CarreraException.class, () -> crear("<b>HTML</b>", "Rayo", "Trueno"));
    }

    @Test
    void noAdmiteDosJornadasEnLaMismaFecha() {
        assertThrows(JornadaException.class, () -> sistema.altaJornada(LocalDate.now()));
    }
}
