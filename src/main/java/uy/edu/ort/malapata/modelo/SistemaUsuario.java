package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

public class SistemaUsuario {


	private Usuario[] usuarios;

	public Usuario login(String user, String pass) throws UsuarioInvalidoException {
		Usuario usuario = buscarUsuario(user);
		if(usuario == null){
			throw new UsuarioInvalidoException("Usuario inexistente");
		}
		if(!usuario.passwordCorrecta(pass)){
			throw new UsuarioInvalidoException("Contraseña incorrecta");
		}
		return usuario;
	}

	public Usuario buscarUsuario(String user) {
		return null;
	}

}
