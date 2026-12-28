package uy.edu.ort.malapata.Modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uy.edu.ort.malapata.excepciones.CarreraException;

class CarreraTest {

    private Carrera carrera;

    @BeforeEach
    void crearCarrera() {
        carrera = new Carrera("Gran Premio");
        carrera.agregarParticipacion(new Participacion(new Caballo("Rayo")));
        carrera.agregarParticipacion(new Participacion(new Caballo("Trueno")));
    }

    @Test
    void recorreTodosLosEstados() throws CarreraException {
        assertEquals("Definida", carrera.getEstado().getNombre());

        carrera.abrir();
        assertEquals("Abierta", carrera.getEstado().getNombre());

        carrera.asignarDividendo(1, 1.5f);
        assertEquals("Abierta", carrera.getEstado().getNombre());

        carrera.asignarDividendo(2, 2f);
        assertEquals("Estable", carrera.getEstado().getNombre());

        carrera.cerrar();
        assertEquals("Cerrada", carrera.getEstado().getNombre());

        carrera.finalizar(carrera.getParticipaciones().get(0));
        assertEquals("Finalizada", carrera.getEstado().getNombre());
        assertEquals("Rayo", carrera.getGanador().getCaballo().getNombre());
    }

    @Test
    void noSeAbreConMenosDeDosCaballos() {
        Carrera incompleta = new Carrera("Incompleta");
        incompleta.agregarParticipacion(new Participacion(new Caballo("Solo")));

        assertThrows(CarreraException.class, incompleta::abrir);
    }

    @Test
    void rechazaTransicionesInvalidas() throws CarreraException {
        Participacion ganador = carrera.getParticipaciones().get(0);

        assertThrows(CarreraException.class, carrera::cerrar);
        assertThrows(CarreraException.class, () -> carrera.finalizar(ganador));

        carrera.abrir();
        assertThrows(CarreraException.class, carrera::abrir);
        assertThrows(CarreraException.class, carrera::cerrar);
    }

    @Test
    void asignaElDividendoAlCaballoIndicado() throws CarreraException {
        carrera.setNumero(1);
        carrera.abrir();
        carrera.asignarDividendo(2, 3.5f);

        assertEquals(-1f, carrera.getParticipaciones().get(0).getDividendo());
        assertEquals(3.5f, carrera.getParticipaciones().get(1).getDividendo());
    }

    @Test
    void rechazaDividendosInvalidos() throws CarreraException {
        assertThrows(CarreraException.class, () -> carrera.asignarDividendo(1, 2f));

        carrera.abrir();
        assertThrows(CarreraException.class, () -> carrera.asignarDividendo(1, 0f));
        assertThrows(CarreraException.class, () -> carrera.asignarDividendo(1, Float.NaN));
        assertThrows(CarreraException.class, () -> carrera.asignarDividendo(9, 2f));
    }
}
