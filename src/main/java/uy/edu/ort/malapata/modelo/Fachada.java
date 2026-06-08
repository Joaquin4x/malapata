package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.excepciones.JornadaException;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

public class Fachada {

	private static Fachada instancia;

	private SistemaUsuario sistemaUsuario;
	private SistemaApuestas sistemaApuestas;

	private Fachada() {
		sistemaUsuario = new SistemaUsuario();
		sistemaApuestas = new SistemaApuestas();
	}

	public static Fachada getInstancia() {
		if (instancia == null) {
			instancia = new Fachada();
		}
		return instancia;
	}

	public Usuario login(String username, String password) throws UsuarioInvalidoException {
		return sistemaUsuario.login(username, password);
	}

	public void crearCarrera(Date fechaJornada, String nombreCarrera, ArrayList<String> nombreCaballos) {

	}

	public void altaJornada(LocalDate fecha) throws JornadaException {
		sistemaApuestas.altaJornada(fecha);
	}

}