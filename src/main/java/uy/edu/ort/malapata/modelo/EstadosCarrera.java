package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public abstract class EstadosCarrera {

	private Carrera carrera;
	
	public EstadosCarrera(Carrera carrera) {
		this.carrera = carrera;
	}
	public Carrera getCarrera() {
		return carrera;
	}


	public abstract void  abrir() throws CarreraException;

	public abstract void cerrar() throws CarreraException;

	public abstract void finalizar(Participacion participacion) throws CarreraException;

	public abstract String getNombre();
}
