package uy.edu.ort.malapata.Modelo;

public abstract class Usuario {

	private String username;

	private String pass;

	private String nombreCompleto;

	public boolean passwordCorrecta(String pass) {
		return this.pass.equals(pass);
	}
	public String getUsername() {
		return username;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
}
