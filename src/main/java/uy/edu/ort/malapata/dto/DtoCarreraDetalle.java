package uy.edu.ort.malapata.dto;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.malapata.Modelo.Carrera;
import uy.edu.ort.malapata.Modelo.EstadosCarrera;
import uy.edu.ort.malapata.Modelo.Participacion;

public class DtoCarreraDetalle {

	private int id;

	private String nombre;

	private int numero;

	private String estado;

	private float totalApostado;

	private ArrayList<DtoParticipacionDetalle> participaciones;

	public DtoCarreraDetalle(Carrera carrera) {
		this.id = carrera.getId();
		this.numero = carrera.getNumero();
		this.nombre = carrera.getNombre();
		this.estado = carrera.getEstado().getNombre();
		this.totalApostado = carrera.getTotalApostado();

		this.participaciones = new ArrayList<>();
		for (Participacion p : carrera.getParticipaciones()) {
			participaciones.add(new DtoParticipacionDetalle(p));
		}

	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public int getNumero() {
		return numero;
	}

	public String getEstado() {
		return estado;
	}

	public float getTotalApostado() {
		return totalApostado;
	}

	public ArrayList<DtoParticipacionDetalle> getParticipaciones() {
		return participaciones;
	}
}
