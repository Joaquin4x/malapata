package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.dto.DtoCarreraListado;
import uy.edu.ort.malapata.excepciones.JornadaException;

public class SistemaApuestas {

	private ArrayList<Jornada> jornadas;

	public SistemaApuestas() {
		this.jornadas = new ArrayList<>();
	}

	public boolean existeJornada(LocalDate fecha) {
		for (Jornada jornada : jornadas) {
			if (jornada.getFecha().equals(fecha)) {
				return true;
			}
		}
		return false;
	}

	public void crearCarrera(LocalDate fechaJornada, String nombre, ArrayList<String> caballos) throws JornadaException {
		Jornada jornada = buscarJornada(fechaJornada);
		if (jornada == null) {
			throw new JornadaException("No existe una jornada para la fecha indicada.");
		}
		Carrera carrera = new Carrera(nombre);
		for(String nombreCaballo : caballos) {
			
			Caballo caballo = new Caballo(nombreCaballo);
			Participacion participacion = new Participacion(caballo);
			carrera.agregarParticipacion(participacion);
		}
		jornada.agregarCarrera(carrera);
	}

    private Jornada buscarJornada(LocalDate fechaJornada) {
		for (Jornada jornada : jornadas) {
			if (jornada.getFecha().equals(fechaJornada)) {
				return jornada;
			}
		}
		return null;
	}

	public void altaJornada(LocalDate fecha) throws JornadaException {
        if(existeJornada(fecha)) {
			throw new JornadaException("Ya existe una jornada para la fecha indicada.");
		}
		Jornada nuevaJornada = new Jornada(fecha);
		jornadas.add(nuevaJornada);
		}

	public ArrayList<Jornada> obtenerJornadas() {
		return jornadas;
	}

	public ArrayList<DtoCarreraListado> obtenerCarreras(LocalDate fecha) {
		Jornada jornada = buscarJornada(fecha);
		ArrayList<DtoCarreraListado> resultado = new ArrayList<>();
		for (Carrera carrera : jornada.getCarreras()) {
			resultado.add(new DtoCarreraListado(carrera));
		}
		return resultado;
	}
    }
