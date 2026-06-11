package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

public class SistemaUsuario {


	private ArrayList<Usuario> usuarios;

	public SistemaUsuario() {
		this.usuarios = new ArrayList<>();
	}

	public Usuario login(String user, String pass) throws UsuarioInvalidoException {
		System.out.println("Login usuario: " + user);
		System.out.println("Cantidad usuarios: " + usuarios.size());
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
		for (Usuario usuario : usuarios) {
			if (usuario.getUsername().equals(user)) {
				return usuario;
			}
		}
		return null;
	}

	public void agregar(Usuario usuario) {
		usuarios.add(usuario);
		System.out.println("Usuario agregado: " + usuario.getUsername());
	}

}
