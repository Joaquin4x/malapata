package uy.edu.ort.malapata.dto;

import uy.edu.ort.malapata.Modelo.Usuario;

public class DtoUsuario {

	private String username;

	private String nombreCompleto;

	private String tipoUsuario;

	public DtoUsuario(Usuario usuario) {
		this.username =  usuario.getUsername();
		this.nombreCompleto = usuario.getNombreCompleto();
		this.tipoUsuario = usuario.getClass().getSimpleName();
	}
	public String getUsername() {
		return username;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public String getTipoUsuario() {
		return tipoUsuario;
	}
}
