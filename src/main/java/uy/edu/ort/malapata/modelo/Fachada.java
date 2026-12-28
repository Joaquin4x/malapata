package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.dto.DtoAdminDashboard;
import uy.edu.ort.malapata.dto.DtoCarreraDetalle;
import uy.edu.ort.malapata.dto.DtoCarreraListado;
import uy.edu.ort.malapata.dto.DtoConfirmacionApuesta;
import uy.edu.ort.malapata.dto.DtoJugadorDashboard;
import uy.edu.ort.malapata.dto.DtoPanelJugador;
import uy.edu.ort.malapata.excepciones.ApuestaException;
import uy.edu.ort.malapata.excepciones.CarreraException;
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

	public void crearCarrera(LocalDate fechaJornada, String nombreCarrera, ArrayList<String> nombreCaballos)
			throws JornadaException, CarreraException {
		sistemaApuestas.crearCarrera(fechaJornada, nombreCarrera, nombreCaballos);
	}

	// Métodos para agregar usuarios (administradores y jugadores)
	public void agregar(Usuario usuario) {

		sistemaUsuario.agregar(usuario);
	}
	// JORNADAS

	public void altaJornada(LocalDate fecha) throws JornadaException {
		sistemaApuestas.altaJornada(fecha);
	}

	public ArrayList<DtoCarreraListado> obtenerCarreras(LocalDate fecha) {
		return sistemaApuestas.obtenerCarreras(fecha);
	}

	// CARRERAS

	public void abrirCarrera(int idCarrera) throws CarreraException {
		sistemaApuestas.abrirCarrera(idCarrera);
	}

	public void asignarDividendo(int idCarrera, int numeroCaballo, float dividendo) throws CarreraException {
		sistemaApuestas.asignarDividendo(idCarrera, numeroCaballo, dividendo);
	}

	public DtoAdminDashboard obtenerDashboard(LocalDate fecha) throws JornadaException {
		return sistemaApuestas.obtenerDashboard(fecha);
	}

	public DtoCarreraDetalle obtenerCarrera(int id) throws CarreraException {
		return sistemaApuestas.obtenerCarrera(id);
	}

	public void cerrarCarrera(int idCarrera) throws CarreraException {
		sistemaApuestas.cerrarCarrera(idCarrera);
	}

	public void finalizarCarrera(int idCarrera, int numeroCaballo) throws CarreraException {
		sistemaApuestas.finalizarCarrera(idCarrera, numeroCaballo);
	}

	public DtoJugadorDashboard loginJugador(String usuario, String password) throws UsuarioInvalidoException {
		Jugador jugador = sistemaUsuario.loginJugador(usuario, password);
		return new DtoJugadorDashboard(jugador.getId(), jugador.getUsername(), jugador.getSaldo());
	}

	public DtoPanelJugador obtenerDashboardJugador(int idJugador) throws UsuarioInvalidoException {
		return sistemaUsuario.obtenerDashboardJugador(idJugador);
	}

	// APUESTAS

	public DtoConfirmacionApuesta prepararApuesta(int idJugador, int idCarrera, int numeroCaballo,
			String modalidad, float monto) throws ApuestaException, UsuarioInvalidoException {
		Jugador jugador = sistemaUsuario.buscarJugadorPorId(idJugador);
		return sistemaApuestas.prepararApuesta(jugador, idCarrera, numeroCaballo, modalidad, monto);
	}

	// synchronized: dos confirmaciones simultáneas no pueden gastar el mismo saldo
	public synchronized void confirmarApuesta(int idJugador, String password, int idCarrera, int numeroCaballo,
			String modalidad, float monto) throws ApuestaException, UsuarioInvalidoException {
		Jugador jugador = sistemaUsuario.buscarJugadorPorId(idJugador);
		if (!jugador.passwordCorrecta(password)) {
			throw new UsuarioInvalidoException("Contraseña incorrecta");
		}
		sistemaApuestas.registrarApuesta(jugador, idCarrera, numeroCaballo, modalidad, monto);
	}

    public Jugador buscarUsuario(String string) throws UsuarioInvalidoException{
		return sistemaUsuario.buscarJugador(string);
	}


}