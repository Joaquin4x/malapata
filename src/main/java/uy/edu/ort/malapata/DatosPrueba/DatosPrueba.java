package uy.edu.ort.malapata.DatosPrueba;

import java.time.LocalDate;
import java.util.ArrayList;

import uy.edu.ort.malapata.Modelo.Administrador;
import uy.edu.ort.malapata.Modelo.Apuesta;
import uy.edu.ort.malapata.Modelo.Caballo;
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
                        // Usuarios
                        fachada.agregar(
                                        new Administrador(
                                                        "admin",
                                                        "admin123",
                                                        "Administrador"));
                        fachada.agregar(
                                        new Jugador(
                                                        "jugador1",
                                                        "pass1",
                                                        "Jugador Uno"));
                        fachada.agregar(
                                        new Jugador(
                                                        "jugador2",
                                                        "pass2",
                                                        "Jugador Dos"));
                        fachada.agregar(
                                        new Jugador(
                                                        "jugador3",
                                                        "pass3",
                                                        "Jugador Tres"));

                        // Apuesta
/*                         Jugador jugador1 = (Jugador) fachada.buscarUsuario("jugador1");

                        Jugador jugador2 = (Jugador) fachada.buscarUsuario("jugador2");
 */
                        // Jornadas
                        fachada.altaJornada(LocalDate.now().minusDays(7));
                        fachada.altaJornada(LocalDate.now().minusDays(1));
                        fachada.altaJornada(LocalDate.now());
                        fachada.altaJornada(LocalDate.now().plusDays(1));
                        fachada.altaJornada(LocalDate.now().plusDays(7));
                        // Carreras
                        ArrayList<String> c1 = new ArrayList<>();
                        c1.add("Relampago");
                        c1.add("Tornado");
                        c1.add("Pegaso");
                        c1.add("Centella");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Gran Premio Apertura",
                                        c1);

                        ArrayList<String> c2 = new ArrayList<>();
                        c2.add("Rayo");
                        c2.add("Trueno");
                        c2.add("Huracan");
                        c2.add("Titan");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Clasico Malapata",
                                        c2);

                        ArrayList<String> c3 = new ArrayList<>();
                        c3.add("Cometa");
                        c3.add("Estrella");
                        c3.add("Meteorito");
                        c3.add("Galaxia");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Copa Invierno",
                                        c3);

                        ArrayList<String> c4 = new ArrayList<>();
                        c4.add("Tormenta");
                        c4.add("Vendaval");
                        c4.add("Ciclon");
                        c4.add("Furia");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Clasico del Sur",
                                        c4);

                        ArrayList<String> c5 = new ArrayList<>();
                        c5.add("Fuego");
                        c5.add("Roca");
                        c5.add("Aire");
                        c5.add("Agua");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Copa Actual",
                                        c5);

                        ArrayList<String> c6 = new ArrayList<>();
                        c6.add("Solar");
                        c6.add("Lunar");
                        c6.add("Cosmos");
                        c6.add("Nebulosa");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Premio Eclipse",
                                        c6);

                        ArrayList<String> c7 = new ArrayList<>();
                        c7.add("Jaguar");
                        c7.add("Puma");
                        c7.add("Leopardo");
                        c7.add("Tigre");

                        fachada.crearCarrera(
                                        LocalDate.now(),
                                        "Clasico Felinos",
                                        c7);
                        ArrayList<String> c8 = new ArrayList<>();
                        c8.add("Rayo Azul");
                        c8.add("Flecha");
                        c8.add("Centurion");
                        c8.add("Imperio");

                        fachada.crearCarrera(
                                        LocalDate.now().plusDays(7),
                                        "Premio Primavera",
                                        c8);
                        ArrayList<String> c9 = new ArrayList<>();
                        c9.add("Dragon");
                        c9.add("Fenix");
                        c9.add("Quimera");
                        c9.add("Grifo");

                        fachada.crearCarrera(
                                        LocalDate.now().plusDays(7),
                                        "Gran Final",
                                        c9);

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

}
