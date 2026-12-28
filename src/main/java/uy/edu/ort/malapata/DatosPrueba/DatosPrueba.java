package uy.edu.ort.malapata.DatosPrueba;

import java.time.LocalDate;
import java.util.ArrayList;

import uy.edu.ort.malapata.Modelo.Administrador;
import uy.edu.ort.malapata.Modelo.Apuesta;
import uy.edu.ort.malapata.Modelo.Carrera;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.Modelo.Jornada;
import uy.edu.ort.malapata.Modelo.Jugador;
import uy.edu.ort.malapata.Modelo.ModalidadSimple;
import uy.edu.ort.malapata.Modelo.Participacion;

public class DatosPrueba {

    public static void cargar() {

        System.out.println("Cargando datos de prueba...");

        Fachada fachada = Fachada.getInstancia();

        try {

            fachada.agregar(new Administrador("admin", "admin123", "Administrador"));

            fachada.agregar(new Jugador("jugador1", "pass1", "Jugador Uno"));
            fachada.agregar(new Jugador("jugador2", "pass2", "Jugador Dos"));
            fachada.agregar(new Jugador("jugador3", "pass3", "Jugador Tres"));

            // Saldo inicial para poder apostar
            fachada.buscarUsuario("jugador1").acreditarSaldo(10000);
            fachada.buscarUsuario("jugador2").acreditarSaldo(10000);
            fachada.buscarUsuario("jugador3").acreditarSaldo(10000);

            fachada.altaJornada(LocalDate.now().minusDays(7));
            fachada.altaJornada(LocalDate.now().minusDays(1));
            fachada.altaJornada(LocalDate.now());
            fachada.altaJornada(LocalDate.now().plusDays(1));
            fachada.altaJornada(LocalDate.now().plusDays(7));

            crearCarreras(fachada);

            abrirCarrerasYAsignarDividendos(fachada);

            cargarApuestasDePrueba(fachada);

            System.out.println("Jornadas: " + fachada.getJornadas().size());

            for (Jornada j : fachada.getJornadas()) {
                System.out.println(
                        j.getFecha() +
                        " -> carreras: " +
                        j.getCarreras().size());
            }

        } catch (Exception e) {
            System.out.println("Error al cargar datos de prueba: " + e.getMessage());
        }
    }

    private static void crearCarreras(Fachada fachada) throws Exception {

        ArrayList<String> c1 = new ArrayList<>();
        c1.add("Relampago");
        c1.add("Tornado");
        c1.add("Pegaso");
        c1.add("Centella");

        fachada.crearCarrera(LocalDate.now(), "Gran Premio Apertura", c1);

        ArrayList<String> c2 = new ArrayList<>();
        c2.add("Rayo");
        c2.add("Trueno");
        c2.add("Huracan");
        c2.add("Titan");

        fachada.crearCarrera(LocalDate.now(), "Clasico Malapata", c2);

        ArrayList<String> c3 = new ArrayList<>();
        c3.add("Cometa");
        c3.add("Estrella");
        c3.add("Meteorito");
        c3.add("Galaxia");

        fachada.crearCarrera(LocalDate.now(), "Copa Invierno", c3);

        ArrayList<String> c4 = new ArrayList<>();
        c4.add("Tormenta");
        c4.add("Vendaval");
        c4.add("Ciclon");
        c4.add("Furia");

        fachada.crearCarrera(LocalDate.now(), "Clasico del Sur", c4);

        ArrayList<String> c5 = new ArrayList<>();
        c5.add("Fuego");
        c5.add("Roca");
        c5.add("Aire");
        c5.add("Agua");

        fachada.crearCarrera(LocalDate.now(), "Copa Actual", c5);

        ArrayList<String> c6 = new ArrayList<>();
        c6.add("Solar");
        c6.add("Lunar");
        c6.add("Cosmos");
        c6.add("Nebulosa");

        fachada.crearCarrera(LocalDate.now(), "Premio Eclipse", c6);

        ArrayList<String> c7 = new ArrayList<>();
        c7.add("Jaguar");
        c7.add("Puma");
        c7.add("Leopardo");
        c7.add("Tigre");

        fachada.crearCarrera(LocalDate.now(), "Clasico Felinos", c7);

        ArrayList<String> c8 = new ArrayList<>();
        c8.add("Rayo Azul");
        c8.add("Flecha");
        c8.add("Centurion");
        c8.add("Imperio");

        fachada.crearCarrera(LocalDate.now().plusDays(7), "Premio Primavera", c8);

        ArrayList<String> c9 = new ArrayList<>();
        c9.add("Dragon");
        c9.add("Fenix");
        c9.add("Quimera");
        c9.add("Grifo");

        fachada.crearCarrera(LocalDate.now().plusDays(7), "Gran Final", c9);
    }

    private static void abrirCarrerasYAsignarDividendos(Fachada fachada) {

        for (Jornada j : fachada.getJornadas()) {

            for (Carrera carrera : j.getCarreras()) {

                try {
                    carrera.abrir();

                    float dividendo = 1.5f;

                    for (Participacion p : carrera.getParticipaciones()) {
                        p.setDividendo(dividendo);
                        dividendo += 0.5f;
                    }

                    carrera.actualizarEstadoDividendos();

                } catch (Exception e) {
                    System.out.println(
                            "No se pudo abrir/asignar dividendos a "
                            + carrera.getNombre()
                            + ": "
                            + e.getMessage());
                }
            }
        }
    }

    private static void cargarApuestasDePrueba(Fachada fachada) throws Exception {

        Jugador jugador1 =
                (Jugador) fachada.buscarUsuario("jugador1");

        Jugador jugador2 =
                (Jugador) fachada.buscarUsuario("jugador2");

        Jornada jornadaHoy = null;

        for (Jornada j : fachada.getJornadas()) {
            if (j.getFecha().equals(LocalDate.now())) {
                jornadaHoy = j;
            }
        }

        if (jornadaHoy == null || jornadaHoy.getCarreras().size() < 2) {
            return;
        }

        Carrera carrera1 =
                jornadaHoy.getCarreras().get(0);

        Carrera carrera2 =
                jornadaHoy.getCarreras().get(1);

        Participacion caballo1 =
                carrera1.getParticipaciones().get(0);

        Participacion caballo2 =
                carrera1.getParticipaciones().get(1);

        Participacion caballo3 =
                carrera2.getParticipaciones().get(2);

        ModalidadSimple simple =
                new ModalidadSimple();

        Apuesta apuesta1 =
                new Apuesta(
                        500,
                        simple,
                        caballo1,
                        jugador1
                );

        Apuesta apuesta2 =
                new Apuesta(
                        300,
                        simple,
                        caballo2,
                        jugador1
                );

        Apuesta apuesta3 =
                new Apuesta(
                        700,
                        simple,
                        caballo3,
                        jugador2
                );

        caballo1.agregarApuesta(apuesta1);
        caballo2.agregarApuesta(apuesta2);
        caballo3.agregarApuesta(apuesta3);

        jugador1.agregarApuesta(apuesta1);
        jugador1.agregarApuesta(apuesta2);

        jugador2.agregarApuesta(apuesta3);

        carrera1.agregarObservador(jugador1);
        carrera2.agregarObservador(jugador2);
    }
}