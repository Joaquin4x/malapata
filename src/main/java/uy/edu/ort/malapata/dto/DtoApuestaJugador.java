package uy.edu.ort.malapata.dto;

import java.time.LocalDate;

import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoApuestaJugador {

public DtoApuestaJugador(
        LocalDate fecha,
        int numeroCarrera,
        String nombreCarrera,
        int numeroCaballo,
        String nombreCaballo,
        float montoApostado,
        String tipoApuesta,
        float montoCobrado,
        String dividendoFinal2,
        String estado) {

    this.fecha = fecha;
    this.numeroCarrera = numeroCarrera;
    this.carrera = nombreCarrera;
    this.numeroCaballo = numeroCaballo;
    this.caballo = nombreCaballo;
    this.montoAPostado = montoApostado;
    this.tipoApuesta = tipoApuesta;
    this.montoCobrado = montoCobrado;
    this.dividendoFinal = dividendoFinal2;
    this.estado = estado;
}

	private int id;

	private LocalDate fecha;

	public LocalDate getFecha() {
		return fecha;
	}

	private String carrera;

	private int numeroCarrera;

	private String caballo;

	private int numeroCaballo;

	private String modalidad;

	private float montoAPostado;

	private float montoCobrado;

	private String tipoApuesta;

	private String dividendoFinal;

	private String estado;

	public int getId() {
		return id;
	}

	public String getCarrera() {
		return carrera;
	}

	public int getNumeroCarrera() {
		return numeroCarrera;
	}

	public String getCaballo() {
		return caballo;
	}

	public int getNumeroCaballo() {
		return numeroCaballo;
	}

	public String getModalidad() {
		return modalidad;
	}

	public float getMontoAPostado() {
		return montoAPostado;
	}

	public float getMontoCobrado() {
		return montoCobrado;
	}

	public String getTipoApuesta() {
		return tipoApuesta;
	}

	public String getDividendoFinal() {
		return dividendoFinal;
	}

	public String getEstado() {
		return estado;
	}

}
