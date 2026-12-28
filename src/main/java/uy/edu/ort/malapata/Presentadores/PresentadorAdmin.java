package uy.edu.ort.malapata.Presentadores;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.malapata.dto.DtoJornada;
import uy.edu.ort.malapata.excepciones.CarreraException;
import uy.edu.ort.malapata.excepciones.JornadaException;
import uy.edu.ort.malapata.Modelo.Fachada;
import uy.edu.ort.malapata.Modelo.Jornada;
import uy.edu.ort.malapata.dto.DtoAdminDashboard;
import uy.edu.ort.malapata.dto.DtoCarreraDetalle;
import uy.edu.ort.malapata.dto.DtoCarreraListado;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/admin")
public class PresentadorAdmin {
	private Fachada fachada;

	public PresentadorAdmin(Fachada fachada) {
		this.fachada = fachada;
	}

	@GetMapping("/dashboard")
	public DtoAdminDashboard dashboard(@RequestParam LocalDate fecha) throws JornadaException {
		return fachada.obtenerDashboard(fecha);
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
			@RequestParam ArrayList<String> caballos) throws JornadaException, CarreraException {
		fachada.crearCarrera(fechaJornada, nombreCarrera, caballos);
		return Commands.create(carreraRegistrada());
	}

	@GetMapping("/carreras")
	public ArrayList<DtoCarreraListado> obtenerCarreras(@RequestParam LocalDate fecha) {
		return fachada.obtenerCarreras(fecha);
	}

	@PostMapping("/abrirCarrera")
	public Commands abrirCarrera(@RequestParam int idCarrera) throws CarreraException {
		fachada.abrirCarrera(idCarrera);
		return Commands.create(carreraAbierta());
	}

	@PostMapping("/asignarDividendo")
	public Commands asignarDividendo(@RequestParam int idCarrera, @RequestParam int numeroCaballo,
			@RequestParam float dividendo) throws CarreraException {
		fachada.asignarDividendo(idCarrera, numeroCaballo, dividendo);
		return Commands.create(new Command("mostrarMensaje", "Dividendo asignado exitosamente."));
	}

	@PostMapping("/cerrarCarrera")
	public Commands cerrarCarrer(@RequestParam int idCarrera) throws CarreraException {
		fachada.cerrarCarrera(idCarrera);

		return Commands.create(cerrarCarrera());
	}

	@PostMapping("/finalizarCarrera")
	public Commands finalizarCarrera(
			@RequestParam int idCarrera,
			@RequestParam int numeroCaballo)
			throws CarreraException {

		fachada.finalizarCarrera(
				idCarrera,
				numeroCaballo);

		return Commands.create(
				new Command(
						"mostrarMensaje",
						"Carrera finalizada exitosamente."));
	}

	@PostMapping("/carrera")
	public Commands obtenerCarrera(@RequestParam int id) throws CarreraException {
		DtoCarreraDetalle dto = fachada.obtenerCarrera(id);
		return Commands.create(
				new Command("mostrarCarrera", dto));
	}

	@PostMapping("/logout")
	public void logout(HttpSession session) {
		session.invalidate();
	}
	

	private Command cerrarCarrera() {
		return new Command(
				"mostrarMensaje",
				"Carrera cerrada exitosamente");
	}

	private Command carreraAbierta() {
		return new Command(
				"mostrarMensaje",
				"Carrera abierta exitosamente.");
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
