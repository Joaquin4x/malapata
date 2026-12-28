package uy.edu.ort.malapata.dto;

import uy.edu.ort.malapata.Modelo.Carrera;
import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoCarreraListado {

	public DtoCarreraListado(Carrera carrera) {
		this.id = carrera.getId();
		this.numero = carrera.getNumero();
		this.nombre = carrera.getNombre();
		this.estado = carrera.getEstado().getNombre();
		this.cantCaballos = carrera.getParticipaciones().size();
		this.cantApuestas = carrera.getCantidadApuestas();
		this.totalApostado = carrera.getTotalApostado();
		this.totalPagado = carrera.getTotalPagado();
		if(carrera.getGanador() != null) {
			this.dividendoFinal = carrera.getGanador().getDividendo();
			this.nombreGanador = carrera.getGanador().getCaballo().getNombre();
		}
	}

    private int id;

	private int numero;

	private String nombre;

	private String estado;

	private String nombreGanador;

	private float totalPagado;

	private float totalApostado;

	private int cantApuestas;

	private float dividendoFinal;

	private int cantCaballos;

	public int getCantCaballos() {
		return cantCaballos;
	}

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

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getNombreGanador() {
		return nombreGanador;
	}

	public void setNombreGanador(String nombreGanador) {
		this.nombreGanador = nombreGanador;
	}

	public float getTotalPagado() {
		return totalPagado;
	}

	public float getTotalApostado() {
		return totalApostado;
	}

	public int getCantApuestas() {
		return cantApuestas;
	}

	public float getDividendoFinal() {
		return dividendoFinal;
	}

}
