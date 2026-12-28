package uy.edu.ort.malapata.Presentadores;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.Modelo.Jugador;
import uy.edu.ort.malapata.Modelo.Usuario;
import uy.edu.ort.malapata.dto.DtoApuestaJugador;
import uy.edu.ort.malapata.dto.DtoCarreraApuesta;
import uy.edu.ort.malapata.dto.DtoJugadorDashboard;
import uy.edu.ort.malapata.dto.DtoModalidad;
import uy.edu.ort.malapata.dto.DtoPanelJugador;
import uy.edu.ort.malapata.dto.DtoUsuario;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/jugador")
public class PresentadorJugador {
	private Fachada fachada;

	public PresentadorJugador(Fachada fachada) {
		this.fachada = fachada;
	}

	@PostMapping("/login")
	public Commands login(HttpSession session, @RequestParam String usuario, @RequestParam String password)
			throws UsuarioInvalidoException {
		DtoJugadorDashboard jugador = fachada.loginJugador(usuario, password);
		session.setAttribute("usuario", jugador);
		return Commands.create(new Command("loginJugadorOk",jugador));

	}

	@PostMapping("/dashboard")
	public Commands dashboard(HttpSession session) throws UsuarioInvalidoException {
		DtoPanelJugador dto = fachada.obtenerDashboardJugador(SesionJugador.idLogueado(session));
		return Commands.create(new Command("mostrarDashboardJugador",dto));
	}

	@PostMapping("/logout")
	public void logout(HttpSession session) {
		session.invalidate();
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
