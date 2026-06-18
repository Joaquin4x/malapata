package uy.edu.ort.malapata.Modelo;

public class Jugador extends Usuario {

	private double saldo;

	private Apuesta[] apuesta;

	public Jugador(String username, String pass, String nombreCompleto) {
		super(username, pass, nombreCompleto);
	}

    public void acreditarSaldo(float premio) {
		saldo += premio;
	}
}
