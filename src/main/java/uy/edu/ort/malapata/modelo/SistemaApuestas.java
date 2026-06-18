package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import uy.edu.ort.malapata.dto.DtoAdminDashboard;
import uy.edu.ort.malapata.dto.DtoCarreraDetalle;
import uy.edu.ort.malapata.dto.DtoCarreraListado;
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
			throws JornadaException {
		Jornada jornada = buscarJornada(fechaJornada);
		if (jornada == null) {
			throw new JornadaException("No existe una jornada para la fecha indicada.");
		}
		Carrera carrera = new Carrera(nombre);
		for (String nombreCaballo : caballos) {

			Caballo caballo = new Caballo(nombreCaballo);
			Participacion participacion = new Participacion(caballo);
			carrera.agregarParticipacion(participacion);
		}
		jornada.agregarCarrera(carrera);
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
