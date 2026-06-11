package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Jornada {

	private LocalDate fecha;

	private ArrayList<Carrera> carreras;

	public ArrayList<Carrera> getCarreras() {
        return carreras;
    }

    public void setCarreras(ArrayList<Carrera> carreras) {
        this.carreras = carreras;
    }

    public Jornada(LocalDate fecha) {
        this.fecha = fecha;
        this.carreras = new ArrayList<>();
    }

    public void agregarCarrera(Carrera carrera) {
        this.carreras.add(carrera);
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

}
