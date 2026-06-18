package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

public class Jugador extends Usuario {

	private int id;

	private float saldo;

	private ArrayList<Apuesta> apuestas;

	public void setApuestas(ArrayList<Apuesta> apuestas) {
		this.apuestas = apuestas;
	}

	public ArrayList<Apuesta> getApuestas() {
		return apuestas;
	}

	public Jugador(String username, String pass, String nombreCompleto) {
		super(username, pass, nombreCompleto);
		this.apuestas = new ArrayList<>();
	}

    public void acreditarSaldo(float premio) {
		saldo += premio;
	}

	public int getId() {
		return id;
	}

	public float getSaldo() {
		return saldo;
	}

	public ArrayList<Apuesta> getApuesta() {
		return apuestas;
	}

	public float getMontoTotalApostado() {
		float total = 0;
		for(Apuesta a : apuestas){
			total += a.getMonto();
		}
		return total;
	}

public float getMontoTotalGanado() {

    float total = 0;

    for (Apuesta a : apuestas) {
        total += a.calcularCobro();
    }

    return total;
}

public void agregarApuesta(Apuesta apuesta) {
	apuestas.add(apuesta);
}
}
