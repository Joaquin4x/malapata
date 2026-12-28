package uy.edu.ort.malapata.Presentadores;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.dto.DtoJugadorDashboard;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

/** El jugador sale siempre de la sesión, no de un parámetro, para que nadie actúe por otro. */
final class SesionJugador {

	private SesionJugador() {
	}

	static int idLogueado(HttpSession session) throws UsuarioInvalidoException {
		if (session.getAttribute("usuario") instanceof DtoJugadorDashboard jugador) {
			return jugador.getId();
		}
		throw new UsuarioInvalidoException("La sesión venció. Volvé a ingresar.");
	}
}
