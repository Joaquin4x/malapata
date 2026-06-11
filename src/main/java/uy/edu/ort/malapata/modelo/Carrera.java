package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

public class Carrera {
	private int id;

	public int getId() {
		return id;
	}

	private String nombre;

	private int numero;

	private EstadosCarrera estado;

	private Jornada jornada;

	private Participacion ganador;

	private ArrayList<Participacion> participaciones;

	private EstadosCarrera estadosCarrera;

	private Apuesta apuesta;

	public Carrera(String nombre2) {
		this.nombre = nombre;
		this.participaciones = new ArrayList<>();
	}

	public void abrir() {

	}

	public void cerrar() {

	}

	public void finalizar() {

	}

	public float calcularDividendos() {
		return 0;
	}

	public void agregarParticipacion(Participacion participacion) {
		participaciones.add(participacion);
	}

	public String getNombre() {
		return nombre;
	}

	public int getNumero() {
		return numero;
	}

	public EstadosCarrera getEstado() {
		return estado;
	}

	public Jornada getJornada() {
		return jornada;
	}

	public Participacion getGanador() {
		return ganador;
	}

	public ArrayList<Participacion> getParticipaciones() {
		return participaciones;
	}

	public EstadosCarrera getEstadosCarrera() {
		return estadosCarrera;
	}

	public Apuesta getApuesta() {
		return apuesta;
	}
}
