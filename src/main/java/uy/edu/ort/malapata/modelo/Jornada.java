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
        carrera.setNumero(this.carreras.size() + 1);
        this.carreras.add(carrera);
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public float getTotalApostado(){
        float total = 0;
        for(Carrera c: carreras){
            total += c.getTotalApostado();
        }
        return total;
    }


}
