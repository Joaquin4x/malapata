package uy.edu.ort.malapata.dto;

import java.time.LocalDate;
import java.util.List;

import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoCarreraDetalle {

	private int id;

	private String nombre;

	private int numero;

	private EstadosCarrera estado;

	private LocalDate fechaJornada;

	private String nombreGanador;

	private float totalApostado;

	private float dividendoTotal;

	private List<DtoParticipacion> participaciones;

}
