package uy.edu.ort.malapata.Presentadores;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import uy.edu.ort.malapata.dto.DtoJornada;
import uy.edu.ort.malapata.excepciones.JornadaException;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.dto.DtoAdminDashboard;

@RestController
@RequestMapping("/Admin")
public class PresentadorAdmin {
    private Fachada fachada;

    public PresentadorAdmin(Fachada fachada) {
        this.fachada = fachada;
    }

	@PostMapping("/altaJornada")
	public Commands altaJornada(@RequestParam LocalDate fecha) throws JornadaException {
		fachada.altaJornada(fecha);
		return Commands.create(jornadaRegistrada());

	}

	public List<DtoJornada> obtenerJornadas() {
		return null;
	}

	public void obtenerCarrerasFinalizadas() {

	}

	public void obtenerProximasCarreras() {

	}

	public void seleccionarCarrera(int id) {

	}
	private Command jornadaRegistrada() {
		return new Command(
				"mostrarMensaje",
				"Jornada registrada exitosamente.");
	}
}
