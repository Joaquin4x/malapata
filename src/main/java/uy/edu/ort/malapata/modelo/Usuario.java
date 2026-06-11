package uy.edu.ort.malapata.Modelo;

public abstract class Usuario {

	private String username;

	private String pass;

	private String nombreCompleto;

	public Usuario(String username, String pass, String nombreCompleto) {
		this.username = username;
		this.pass = pass;
		this.nombreCompleto = nombreCompleto;
	}
	public boolean passwordCorrecta(String pass) {
		return this.pass.equals(pass);
	}
	public String getUsername() {
		return username;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
}
