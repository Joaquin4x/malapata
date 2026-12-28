package uy.edu.ort.malapata.dto;

import uy.edu.ort.malapata.Modelo.Apuesta;
import uy.edu.ort.malapata.Modelo.Caballo;
import uy.edu.ort.malapata.Modelo.Carrera;

public class DtoConfirmacionApuesta {

	private int numeroCarrera;

	private String nombreCarrera;

	private int numeroCaballo;

	private String nombreCaballo;

	private float dividendoActual;

	private float montoApostado;

	private String tipoApuesta;

	private float montoPagar;

	private float montoPosibleGanancia;

	private float saldoActual;

	public DtoConfirmacionApuesta(Carrera carrera, Apuesta apuesta) {
		Caballo caballo = apuesta.getParticipacion().getCaballo();
		this.numeroCarrera = carrera.getNumero();
		this.nombreCarrera = carrera.getNombre();
		this.numeroCaballo = caballo.getNumero();
		this.nombreCaballo = caballo.getNombre();
		this.dividendoActual = apuesta.getParticipacion().getDividendo();
		this.montoApostado = apuesta.getMonto();
		this.tipoApuesta = apuesta.getModalidad().getNombre();
		this.montoPagar = apuesta.calcularCobro();
		this.montoPosibleGanancia = apuesta.calculaPago();
		this.saldoActual = apuesta.getJugador().getSaldo();
	}

	public int getNumeroCarrera() {
		return numeroCarrera;
	}

	public String getNombreCarrera() {
		return nombreCarrera;
	}

	public int getNumeroCaballo() {
		return numeroCaballo;
	}

	public String getNombreCaballo() {
		return nombreCaballo;
	}

	public float getDividendoActual() {
		return dividendoActual;
	}

	public float getMontoApostado() {
		return montoApostado;
	}

	public String getTipoApuesta() {
		return tipoApuesta;
	}

	public float getMontoPagar() {
		return montoPagar;
	}

	public float getMontoPosibleGanancia() {
		return montoPosibleGanancia;
	}

	public float getSaldoActual() {
		return saldoActual;
	}

}
