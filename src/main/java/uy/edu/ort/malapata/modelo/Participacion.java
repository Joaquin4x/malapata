package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

public class Participacion {

	private float dividendo;

	private float totalApostado;

	private Caballo caballo;

	private ArrayList<Apuesta> apuestas;

	public Participacion(Caballo caballo) {
		this.caballo = caballo;
		this.dividendo = -1;
		this.apuestas = new ArrayList<>();
		this.totalApostado = 0;
	}

    public float getDividendo() {
		return dividendo;
	}

	public void setDividendo(float dividendo){
		this.dividendo = dividendo;
	}

	public boolean tieneDividendoValido(){
		return dividendo > 0;
	}

	public Caballo getCaballo(){
		return caballo;
	}

	public float getTotalApostado() {
		float total = 0;
		for(Apuesta a : apuestas){
			total += a.getMonto();
		}
		return total;
	}

	public void agregarApuesta(Apuesta apuesta){
		apuestas.add(apuesta);
	}

	public ArrayList<Apuesta> getApuestas(){
		return apuestas;
	}

	public int getCantidadApiestas() {
		return apuestas.size();
	}
}
