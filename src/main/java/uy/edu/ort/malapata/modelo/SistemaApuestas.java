package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;

import uy.edu.ort.malapata.excepciones.JornadaException;

public class SistemaApuestas {

	private ArrayList<Jornada> jornadas;


	public boolean existeJornada(LocalDate fecha) {
		for (Jornada jornada : jornadas) {
			if (jornada.getFecha().equals(fecha)) {
				return true;
			}
		}
		return false;
	}

	public void crearCarrera(LocalDate fechaJornada, int numero, String nombre, ArrayList<String> caballos) {

	}

    public void altaJornada(LocalDate fecha) throws JornadaException {
        if(existeJornada(fecha)) {
			throw new JornadaException("Ya existe una jornada para la fecha indicada.");
		}
		Jornada nuevaJornada = new Jornada(fecha);
		jornadas.add(nuevaJornada);
		}
    }
