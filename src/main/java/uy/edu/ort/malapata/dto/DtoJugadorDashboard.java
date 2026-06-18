package uy.edu.ort.malapata.dto;

public class DtoJugadorDashboard {

	private int id;

	private float saldo;

	private float ganado;

	private float apostado;

	private String username;

	private String nombreCompleto;

	public DtoJugadorDashboard (int id, String nombreUsuario, float saldo){
		this.id = id;
		this.username = nombreUsuario;
		this.saldo = saldo;
	}

	public int getId() {
		return id;
	}

	public float getSaldo() {
		return saldo;
	}

	public float getGanado() {
		return ganado;
	}

	public float getApostado() {
		return apostado;
	}

	public String getUsername() {
		return username;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

}
