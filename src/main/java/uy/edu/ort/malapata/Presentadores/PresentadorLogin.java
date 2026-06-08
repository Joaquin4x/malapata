package uy.edu.ort.malapata.Presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.Modelo.Administrador;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.Modelo.Usuario;
import uy.edu.ort.malapata.dto.DtoUsuario;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

@RestController
@RequestMapping("/Login")
public class PresentadorLogin {

	private Fachada fachada;

	public PresentadorLogin(Fachada fachada) {
		this.fachada = fachada;
	}

	@PostMapping("/")
	public Commands login(HttpSession session, @RequestParam String nombreUsuario, @RequestParam String password)
			throws UsuarioInvalidoException {
		Usuario usuario = fachada.login(nombreUsuario, password);
		session.setAttribute("usuario", new DtoUsuario(usuario));
		return Commands.create(accesoPermitido(usuario));
	}

	public void logout(HttpSession session) {
		session.invalidate();

	}

	private Command accesoPermitido(Usuario usuario) {
		if (usuario instanceof Administrador) {
			return new Command(
					"redirect",
					"panelAdmin.html");
		}
		return new Command(
				"redirect",
				"panelJugador.html");
	}
}
