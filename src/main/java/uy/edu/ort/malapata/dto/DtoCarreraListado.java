package uy.edu.ort.malapata.dto;

import uy.edu.ort.malapata.Modelo.Carrera;
import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoCarreraListado {

	public DtoCarreraListado(Carrera carrera) {
		this.id = carrera.getId();
		this.numero = carrera.getNumero();
		this.nombre = carrera.getNombre();
		this.estado = carrera.getEstadosCarrera();
		if(carrera.getGanador() != null) {
			this.nombreGanador = carrera.getGanador().getCaballo().getNombre();
		}
	}

    private int id;

	private int numero;

	private String nombre;

	private EstadosCarrera estado;

	private String nombreGanador;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public EstadosCarrera getEstado() {
		return estado;
	}

	public void setEstado(EstadosCarrera estado) {
		this.estado = estado;
	}

	public String getNombreGanador() {
		return nombreGanador;
	}

	public void setNombreGanador(String nombreGanador) {
		this.nombreGanador = nombreGanador;
	}

}
