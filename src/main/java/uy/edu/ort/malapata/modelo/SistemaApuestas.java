package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.dto.DtoAdminDashboard;
import uy.edu.ort.malapata.dto.DtoCarreraDetalle;
import uy.edu.ort.malapata.dto.DtoCarreraListado;
import uy.edu.ort.malapata.dto.DtoConfirmacionApuesta;
import uy.edu.ort.malapata.excepciones.ApuestaException;
import uy.edu.ort.malapata.excepciones.CarreraException;
import uy.edu.ort.malapata.excepciones.JornadaException;

public class SistemaApuestas {

	private ArrayList<Jornada> jornadas;

	public SistemaApuestas() {
		this.jornadas = new ArrayList<>();
	}

	public boolean existeJornada(LocalDate fecha) {
		for (Jornada jornada : jornadas) {
			if (jornada.getFecha().equals(fecha)) {
				return true;
			}
		}
		return false;
	}

	public void crearCarrera(LocalDate fechaJornada, String nombre, ArrayList<String> caballos)
			throws JornadaException, CarreraException {
		Jornada jornada = buscarJornada(fechaJornada);
		if (jornada == null) {
			throw new JornadaException("No existe una jornada para la fecha indicada.");
		}
		validarCarrera(nombre, caballos);
		Carrera carrera = new Carrera(nombre.trim());
		for (String nombreCaballo : caballos) {

			Caballo caballo = new Caballo(nombreCaballo.trim());
			Participacion participacion = new Participacion(caballo);
			carrera.agregarParticipacion(participacion);
		}
		jornada.agregarCarrera(carrera);
	}

	private void validarCarrera(String nombre, ArrayList<String> caballos) throws CarreraException {
		validarNombre(nombre);
		if (caballos.size() < 2) {
			throw new CarreraException("La carrera debe tener al menos dos caballos.");
		}
		ArrayList<String> vistos = new ArrayList<>();
		for (String caballo : caballos) {
			validarNombre(caballo);
			String clave = caballo.trim().toLowerCase();
			if (vistos.contains(clave)) {
				throw new CarreraException("El caballo " + caballo.trim() + " está repetido.");
			}
			vistos.add(clave);
		}
	}

	// Las pantallas muestran estos nombres como HTML, por eso no se aceptan símbolos como < o >
	private void validarNombre(String nombre) throws CarreraException {
		if (nombre.isBlank()) {
			throw new CarreraException("Los nombres no pueden estar vacíos.");
		}
		if (!nombre.matches("[\\p{L}\\p{N} .'-]+")) {
			throw new CarreraException("Los nombres solo pueden tener letras, números, espacios, puntos, guiones y apóstrofos.");
		}
	}

	public void asignarDividendo(int idCarrera, int numeroCaballo, float dividendo) throws CarreraException {
		Carrera carrera = buscarCarrera(idCarrera);
		if (carrera == null) {
			throw new CarreraException("No existe la carrera.");
		}
		carrera.asignarDividendo(numeroCaballo, dividendo);
	}

	public Jornada buscarJornada(LocalDate fechaJornada) {
		for (Jornada jornada : jornadas) {
			if (jornada.getFecha().equals(fechaJornada)) {
				return jornada;
			}
		}
		return null;
	}

	public void altaJornada(LocalDate fecha) throws JornadaException {
		if (existeJornada(fecha)) {
			throw new JornadaException("Ya existe una jornada para la fecha indicada.");
		}
		Jornada nuevaJornada = new Jornada(fecha);
		jornadas.add(nuevaJornada);
	}

	public ArrayList<Jornada> obtenerJornadas() {
		return jornadas;
	}

	public ArrayList<DtoCarreraListado> obtenerCarreras(LocalDate fecha) {
		Jornada jornada = buscarJornada(fecha);
		ArrayList<DtoCarreraListado> resultado = new ArrayList<>();
		for (Carrera carrera : jornada.getCarreras()) {
			System.out.println("Carrera: " + carrera.getNombre() + " - Numero: " + carrera.getNumero());
			resultado.add(new DtoCarreraListado(carrera));

		}
		return resultado;
	}

	public void abrirCarrera(int idCarrera) throws CarreraException {
		Carrera carrera = buscarCarrera(idCarrera);
		if (carrera == null) {
			throw new CarreraException("No existe la carrera.");
		}
		carrera.abrir();
	}

	public void cerrarCarrera(int idCarrera) throws CarreraException {

		Carrera carrera = buscarCarrera(idCarrera);

		carrera.cerrar();
	}

	private Participacion buscarParticipacion(Carrera carrera, int numeroCaballo) {
		for (Participacion p : carrera.getParticipaciones()) {
			if (p.getCaballo().getNumero() == numeroCaballo) {
				return p;
			}
		}
		return null;
	}

	public void finalizarCarrera(int idCarrera, int numeroCaballo) throws CarreraException {
    Carrera carrera =
        buscarCarrera(idCarrera);

    Participacion ganadora =
        buscarParticipacion(
            carrera,
            numeroCaballo
        );

    if(ganadora == null){
        throw new CarreraException(
            "No se ha encontrado caballo ganador"
        );
    }

    carrera.finalizar(
        ganadora
    );

    carrera.pagarApuestasGanadoras();
    carrera.notificarObservadores();
	}
	private Carrera buscarCarrera(int idCarrera) {
		for (Jornada jornada : jornadas) {
			for (Carrera carrera : jornada.getCarreras()) {
				if (carrera.getId() == idCarrera) {
					return carrera;
				}
			}
		}
		return null;
	}

	// Calcula los datos de la apuesta sin registrarla
	public DtoConfirmacionApuesta prepararApuesta(Jugador jugador, int idCarrera, int numeroCaballo,
			String modalidad, float monto) throws ApuestaException {
		Carrera carrera = buscarCarreraParaApostar(idCarrera);
		Apuesta apuesta = crearApuesta(jugador, carrera, numeroCaballo, modalidad, monto);
		return new DtoConfirmacionApuesta(carrera, apuesta);
	}

	public void registrarApuesta(Jugador jugador, int idCarrera, int numeroCaballo, String modalidad,
			float monto) throws ApuestaException {
		if (monto <= 0) {
			throw new ApuestaException("El monto debe ser mayor a cero.");
		}
		Carrera carrera = buscarCarreraParaApostar(idCarrera);
		Apuesta apuesta = crearApuesta(jugador, carrera, numeroCaballo, modalidad, monto);
		jugador.debitarSaldo(apuesta.calcularCobro());
		apuesta.getParticipacion().agregarApuesta(apuesta);
		jugador.agregarApuesta(apuesta);
		carrera.agregarObservador(jugador);
	}

	private Apuesta crearApuesta(Jugador jugador, Carrera carrera, int numeroCaballo, String modalidad,
			float monto) throws ApuestaException {
		if (!Float.isFinite(monto) || monto < 0) {
			throw new ApuestaException("El monto no es válido.");
		}
		Participacion participacion = buscarParticipacion(carrera, numeroCaballo);
		if (participacion == null) {
			throw new ApuestaException("No existe el caballo.");
		}
		return new Apuesta(monto, crearModalidad(modalidad), participacion, jugador);
	}

	// Solo se apuesta a carreras de hoy en estado Estable, las mismas que muestra el panel
	private Carrera buscarCarreraParaApostar(int idCarrera) throws ApuestaException {
		Jornada hoy = buscarJornada(LocalDate.now());
		if (hoy != null) {
			for (Carrera carrera : hoy.getCarreras()) {
				if (carrera.getId() == idCarrera && carrera.getEstado() instanceof EstadoCarreraEstable) {
					return carrera;
				}
			}
		}
		throw new ApuestaException("La carrera no está disponible para apostar.");
	}

	private Modalidad crearModalidad(String nombre) throws ApuestaException {
		switch (nombre) {
			case "Simple":
				return new ModalidadSimple();
			case "Triple":
				return new ModalidadTriple();
			case "Super":
				return new ModalidadSuper();
			default:
				throw new ApuestaException("No existe el tipo de apuesta.");
		}
	}

	public DtoAdminDashboard obtenerDashboard(LocalDate fecha) throws JornadaException {
		Jornada jornada = buscarJornada(fecha);
		if (jornada == null) {
			throw new JornadaException("No existe la jornada.");
		}
		return new DtoAdminDashboard(jornada);
	}

	public DtoCarreraDetalle obtenerCarrera(int id) throws CarreraException {
		Carrera carrera = buscarCarrera(id);
		if (carrera == null) {
			throw new CarreraException("No existe la carrera");
		}
		return new DtoCarreraDetalle(carrera);
	}
}
