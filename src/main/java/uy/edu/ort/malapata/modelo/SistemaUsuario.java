package uy.edu.ort.malapata.Modelo;

import java.time.LocalDate;
import java.util.ArrayList;

import uy.edu.ort.malapata.dto.DtoApuestaJugador;
import uy.edu.ort.malapata.dto.DtoCaballoCarrera;
import uy.edu.ort.malapata.dto.DtoCarreraApuesta;
import uy.edu.ort.malapata.dto.DtoJugadorDashboard;
import uy.edu.ort.malapata.dto.DtoModalidad;
import uy.edu.ort.malapata.dto.DtoPanelJugador;
import uy.edu.ort.malapata.excepciones.UsuarioInvalidoException;

public class SistemaUsuario {

	private ArrayList<Usuario> usuarios;
	private ArrayList<Jugador> jugadores = new ArrayList<>();
	private ArrayList<Administrador> administradores = new ArrayList<>();

	public SistemaUsuario() {
		this.usuarios = new ArrayList<>();
	}

	public Usuario login(String user, String pass) throws UsuarioInvalidoException {
		System.out.println("Login usuario: " + user);
		System.out.println("Cantidad usuarios: " + usuarios.size());
		Usuario usuario = buscarUsuario(user);
		if (usuario == null) {
			throw new UsuarioInvalidoException("Usuario inexistente");
		}
		if (!usuario.passwordCorrecta(pass)) {
			throw new UsuarioInvalidoException("Contraseña incorrecta");
		}
		return usuario;
	}

	public Usuario buscarUsuario(String user) {
		for (Usuario usuario : usuarios) {
			if (usuario.getUsername().equals(user)) {
				return usuario;
			}
		}
		return null;
	}

	public void agregar(Usuario usuario) {

		if (usuario instanceof Jugador) {
			jugadores.add((Jugador) usuario);
		}

		if (usuario instanceof Administrador) {
			administradores.add((Administrador) usuario);
		}
	}

	public Jugador loginJugador(String usuario, String password) throws UsuarioInvalidoException {
		System.out.println("Cantidad jugadores: " + jugadores.size());
		for (Jugador j : jugadores) {
			System.out.println(
					"Jugador: " +
							j.getUsername() +
							" - " +
							j.getPass());
			if (j.getUsername().equals(usuario) && j.getPass().equals(password)) {
				return j;
			}
		}
		throw new UsuarioInvalidoException("Acceso denegado");
	}

	public void agregarJugador(Jugador jugador) {
		jugadores.add(jugador);
	}

	public DtoPanelJugador obtenerDashboardJugador(int idJugador) throws UsuarioInvalidoException {
		Jugador jugador = buscarJugadorPorId(idJugador);

		return new DtoPanelJugador(jugador.getNombreCompleto(), jugador.getSaldo(), jugador.getMontoTotalApostado(),
				jugador.getMontoTotalGanado(), obtenerTiposApuestas(), obtenerCarrerasDisponibles(),obtenerMisApuestas(jugador));
	}

private ArrayList<DtoCarreraApuesta> obtenerCarrerasDisponibles() {

    ArrayList<DtoCarreraApuesta> res = new ArrayList<>();

    for (Jornada j : Fachada.getInstancia().getJornadas()) {

        for (Carrera c : j.getCarreras()) {

            if (j.getFecha().equals(LocalDate.now()) && c.getEstado().getNombre().equals("Estable")) {

                ArrayList<DtoCaballoCarrera> caballos =
                        new ArrayList<>();

                for (Participacion p : c.getParticipaciones()) {

                    caballos.add(
                        new DtoCaballoCarrera(
                            p.getCaballo().getNumero(),
                            p.getCaballo().getNombre(),
                            p.getDividendo()
                        )
                    );
                }

                res.add(
                    new DtoCarreraApuesta(
                        c.getId(),
                        c.getNumero(),
                        c.getNombre(),
                        c.getEstado().toString(),
                        j.getFecha(),
                        caballos
                    )
                );
            }
        }
    }
	System.out.println(res);
    return res;
}
private ArrayList<DtoApuestaJugador> obtenerMisApuestas(Jugador jugador) {

    ArrayList<DtoApuestaJugador> res = new ArrayList<>();

    for (Apuesta a : jugador.getApuestas()) {

        Participacion participacion =
                a.getParticipacion();

        Carrera carreraEncontrada = null;
        Jornada jornadaEncontrada = null;

        for (Jornada j : Fachada.getInstancia().getJornadas()) {

            for (Carrera c : j.getCarreras()) {

                if (c.getParticipaciones().contains(participacion)) {
                    carreraEncontrada = c;
                    jornadaEncontrada = j;
                }
            }
        }

        if (carreraEncontrada != null && jornadaEncontrada != null) {

            String estado =
                    carreraEncontrada.getEstado().getNombre().equals("Finalizada")
                    ? "Finalizada"
                    : "Por correr";

            String dividendoFinal =
                    carreraEncontrada.getEstado().getNombre().equals("Finalizada")
                    ? String.valueOf(participacion.getDividendo())
                    : "S/E";

            float montoCobrado =
                    carreraEncontrada.getEstado().getNombre().equals("Finalizada")
                    ? a.calcularCobro()
                    : 0;

            res.add(
                new DtoApuestaJugador(
                    jornadaEncontrada.getFecha(),
                    carreraEncontrada.getNumero(),
                    carreraEncontrada.getNombre(),
                    participacion.getCaballo().getNumero(),
                    participacion.getCaballo().getNombre(),
                    a.getMonto(),
                    a.getModalidad().getNombre(),
                    montoCobrado,
                    dividendoFinal,
                    estado
                )
            );
        }
    }

    res.sort(
        (a1, a2) -> a2.getFecha().compareTo(a1.getFecha())
    );

    return res;
}
	private Jugador buscarJugadorPorId(int idJugador)
			throws UsuarioInvalidoException {

		for (Jugador j : jugadores) {

			if (j.getId() == idJugador) {
				return j;
			}
		}

		throw new UsuarioInvalidoException("Jugador no encontrado");
	}

	private ArrayList<DtoModalidad> obtenerTiposApuestas() {
		ArrayList<DtoModalidad> lista = new ArrayList<>();
		lista.add(new DtoModalidad("Simple"));
		lista.add(new DtoModalidad("Triple"));
		lista.add(new DtoModalidad("Super"));
		return lista;
	}

public Jugador buscarJugador(String username)
        throws UsuarioInvalidoException {

    for (Jugador u : jugadores) {

        if (u.getUsername().equals(username)) {
            return u;
        }
    }

    throw new UsuarioInvalidoException("Usuario no encontrado");
}
}
