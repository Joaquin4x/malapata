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

            // Jornadas

            fachada.altaJornada(
                    LocalDate.now());

            fachada.altaJornada(
                    LocalDate.now().plusDays(1));
            // Carreras
            ArrayList<String> caballos = new ArrayList<>();
            caballos.add("Relámpago");
            caballos.add("Tornado");
            caballos.add("Pegaso");
            caballos.add("Centella");
            fachada.crearCarrera(LocalDate.now(), "Gran Premio Apertura", caballos);
           
            ArrayList<String> caballos2 = new ArrayList<>();

            caballos2.add("Rayo");
            caballos2.add("Trueno");
            caballos2.add("Huracan");
            caballos2.add("Titan");

            fachada.crearCarrera(
                    LocalDate.now(),
                    "Clasico Malapata",
                    caballos2);
        } catch (Exception e) {
            System.out.println("Error al cargar datos de prueba: " + e.getMessage());
        }
    }

}
