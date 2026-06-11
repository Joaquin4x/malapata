package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.dto.DtoCarreraListado;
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

	public ArrayList<Jornada> getJornadas() {
		return sistemaApuestas.obtenerJornadas();
	}

	public void crearCarrera(LocalDate fechaJornada, String nombreCarrera, ArrayList<String> nombreCaballos) throws JornadaException {
		sistemaApuestas.crearCarrera(fechaJornada, nombreCarrera, nombreCaballos);
	}


	// Métodos para agregar usuarios (administradores y jugadores)
	public void agregar(Administrador admin) {
		sistemaUsuario.agregar(admin);
	}

	public void agregar(Jugador jugador) {
		sistemaUsuario.agregar(jugador);
	}

	// JORNADAS

	public void altaJornada(LocalDate fecha) throws JornadaException {
		sistemaApuestas.altaJornada(fecha);
	}

    public ArrayList<DtoCarreraListado> obtenerCarreras(LocalDate fecha) {
		return sistemaApuestas.obtenerCarreras(fecha);
	}

}