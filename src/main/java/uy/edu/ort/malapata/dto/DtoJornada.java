package uy.edu.ort.malapata.dto;

import java.time.LocalDate;

public class DtoJornada {

	private LocalDate fecha;

	private int cantidadCarreras;

	public DtoJornada(LocalDate fecha){
		this.fecha = fecha;
	}

	public LocalDate getFecha() {
		return fecha;
	}

}
