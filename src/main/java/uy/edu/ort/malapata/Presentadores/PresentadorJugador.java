package uy.edu.ort.malapata.Presentadores;

import java.util.List;

import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.dto.DtoApuestaJugador;
import uy.edu.ort.malapata.dto.DtoCarreraApuesta;
import uy.edu.ort.malapata.dto.DtoJugaorDashboard;
import uy.edu.ort.malapata.dto.DtoModalidad;

public class PresentadorJugador {

	private Fachada fachada;

	public DtoJugaorDashboard cargarDashboard() {
		return null;
	}

	public List<DtoCarreraApuesta> obtenerCarrerasDisponibles() {
		return null;
	}

	public List<DtoModalidad> obtenerTiposApuestas() {
		return null;
	}

	public List<DtoApuestaJugador> obtenerMisApuestas() {
		return null;
	}

	public void iniciarApuesta(int carreraId, int caballoId, String modalidad, float monto) {

	}

}
