package uy.edu.ort.malapata.dto;

public class DtoCaballoCarrera {

	private int numero;

	private String nombre;

	private float dividendoActual;

	public DtoCaballoCarrera(
			int numero,
			String nombre,
			float dividendoActual) {

		this.numero = numero;
		this.nombre = nombre;
		this.dividendoActual = dividendoActual;
	}

	public int getNumero() {
		return numero;
	}

	public String getNombre() {
		return nombre;
	}

	public float getDividendoActual() {
		return dividendoActual;
	}

}
