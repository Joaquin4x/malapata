package uy.edu.ort.malapata.dto;

import java.time.LocalDate;
import java.util.ArrayList;

import uy.edu.ort.malapata.Modelo.Carrera;
import uy.edu.ort.malapata.Modelo.EstadoCarreraFinalizada;
import uy.edu.ort.malapata.Modelo.Jornada;

public class DtoAdminDashboard {

	private String fecha;

	private float totalApostado;

	private float totalPagado;

	private float comisiones;

	private float balance;

	private int carrerasTotales;

	private int carrerasFinalizadas;

	private int carrerasPendientes;

	

	private ArrayList<DtoCarreraListado> carrerasFinalizadasDetalle;

	private ArrayList<DtoCarreraListado> proximasCarreras;

	public DtoAdminDashboard(Jornada jornada) {

		this.fecha = jornada.getFecha().toString();

		this.carrerasTotales = jornada.getCarreras().size();

		this.carrerasFinalizadas = 0;

		this.totalApostado = 0;
		this.totalPagado = 0;
		this.comisiones = 0;
		this.carrerasFinalizadasDetalle = 
		 new ArrayList<>();
		this.proximasCarreras = 
		 new ArrayList<>();
		for (Carrera carrera : jornada.getCarreras()) {
			System.out.println("Carrera encontrada" + carrera.getNumero() + ' ' + carrera.getNombre()) ;
			if (carrera.getEstado() instanceof EstadoCarreraFinalizada) {
				carrerasFinalizadas++;
				carrerasFinalizadasDetalle.add(new DtoCarreraListado(carrera));
				totalApostado += carrera.getTotalApostado();
				totalPagado += carrera.getTotalPagado();
			}else {
				proximasCarreras.add(new DtoCarreraListado(carrera));
				totalApostado += carrera.getTotalApostado();
			}
		}
		this.carrerasPendientes = carrerasTotales - carrerasFinalizadas;
		this.comisiones = totalApostado * 0.05f;
		this.balance = totalApostado - totalPagado;
		
	}

	public String getFecha() {
		return fecha;
	}

	public float getTotalApostado() {
		return totalApostado;
	}

	public float getTotalPagado() {
		return totalPagado;
	}

	public float getComisiones() {
		return comisiones;
	}

	public float getBalance() {
		return balance;
	}

	public int getCarrerasTotales() {
		return carrerasTotales;
	}

	public int getCarrerasFinalizadas() {
		return carrerasFinalizadas;
	}

	public int getCarrerasPendientes() {
		return carrerasPendientes;
	}

	public ArrayList<DtoCarreraListado> getCarrerasFinalizadasDetalle() {
		return carrerasFinalizadasDetalle;
	}

	public ArrayList<DtoCarreraListado> getProximasCarreras() {
		return proximasCarreras;
	}
}