package uy.edu.ort.malapata.Presentadores;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import uy.edu.ort.malapata.dto.DtoJornada;
import uy.edu.ort.malapata.excepciones.JornadaException;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.Modelo.Jornada;
import uy.edu.ort.malapata.dto.DtoAdminDashboard;
import uy.edu.ort.malapata.dto.DtoCarreraListado;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/admin")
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

	@GetMapping("/jornadas")
	public List<DtoJornada> obtenerJornadas() {
		ArrayList<DtoJornada> resultado = new ArrayList<>();
		for (Jornada j : fachada.getJornadas()) {
			resultado.add(new DtoJornada(j.getFecha()));
		}
		return resultado;
	}

	@PostMapping("/crearCarrera")
	public Commands crearCarrera(@RequestParam LocalDate fechaJornada, @RequestParam String nombreCarrera,
			@RequestParam ArrayList<String> caballos) throws JornadaException {
		fachada.crearCarrera(fechaJornada, nombreCarrera, caballos);
		return Commands.create(carreraRegistrada());
	}
	@GetMapping("/carreras")
	public ArrayList<DtoCarreraListado> obtenerCarreras(@RequestParam LocalDate fecha) {
		return fachada.obtenerCarreras(fecha);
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

	private Command carreraRegistrada() {
	return new Command(
		"mostrarMensaje", 
		"Carrera registrada exitosamente.");	
	}
}
