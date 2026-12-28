package uy.edu.ort.malapata.Presentadores;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.excepciones.ApuestaException;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

@RestController
@RequestMapping("/apuesta")
public class PresentadorConfirmarApuesta {

	private Fachada fachada;

	public PresentadorConfirmarApuesta(Fachada fachada) {
		this.fachada = fachada;
	}

	@PostMapping("/preparar")
	public Commands preparar(HttpSession session, @RequestParam int idCarrera, @RequestParam int numeroCaballo,
			@RequestParam String tipoApuesta, @RequestParam float monto)
			throws ApuestaException, UsuarioInvalidoException {
		return Commands.create(new Command("mostrarApuesta",
				fachada.prepararApuesta(SesionJugador.idLogueado(session), idCarrera, numeroCaballo, tipoApuesta, monto)));
	}

	@PostMapping("/confirmar")
	public Commands confirmar(HttpSession session, @RequestParam int idCarrera, @RequestParam int numeroCaballo,
			@RequestParam String tipoApuesta, @RequestParam float monto, @RequestParam String password)
			throws ApuestaException, UsuarioInvalidoException {
		fachada.confirmarApuesta(SesionJugador.idLogueado(session), password, idCarrera, numeroCaballo, tipoApuesta, monto);
		return Commands.create(new Command("apuestaConfirmada", "Apuesta registrada exitosamente."));
	}

}
