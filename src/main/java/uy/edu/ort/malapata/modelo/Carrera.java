package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class Carrera {
	private int id;

	public int getId() {
		return id;
	}
	private static int ultimoId = 0;

	private String nombre;

	private int numero;

	private EstadosCarrera estado;

	private Jornada jornada;

	private Participacion ganador;

	private ArrayList<Participacion> participaciones;

	private Apuesta apuesta;

	public Carrera(String nombre) {
		this.id = ultimoId++;
		this.nombre = nombre;
		this.participaciones = new ArrayList<>();
		this.estado = new EstadoCarreraDefinida(this);
	}

	public void abrir() throws CarreraException {
		estado.abrir();
	}

	public void cerrar() throws CarreraException {
		estado.cerrar();
	}

	public void finalizar(Participacion ganador) throws CarreraException {
		estado.finalizar(ganador);
	}

	public void setEstado(EstadosCarrera estado) {
		this.estado = estado;
	}

	public float calcularDividendos() {
		return 0;
	}

	public void actualizarEstadoDividendos() {
		boolean todosValidos = true;

		for (Participacion p : participaciones) {
			if (!p.tieneDividendoValido()) {
				todosValidos = false;
				break;
			}
		}
		if (estado instanceof EstadoCarreraAbierta && todosValidos) {
			setEstado(new EstadoCarreraEstable(this));
		}
		if (estado instanceof EstadoCarreraEstable && !todosValidos) {
			setEstado(new EstadoCarreraAbierta(this));
		}
	}

	public float getTotalApostado() {

		float total = 0;

		for (Participacion p : participaciones) {
			total += p.getTotalApostado();
		}

		return total;
	}

	public void asignarDividendo(int numeroCaballo, float dividendo) throws CarreraException {
		Participacion encontrada = null;

		for (Participacion p : participaciones) {
			if (p.getCaballo().getNumero() == numero) {
				encontrada = p;
				break;
			}
		}
		if (encontrada == null) {
			throw new CarreraException("No existe el caballo.");
		}
		encontrada.setDividendo(dividendo);
		actualizarEstadoDividendos();
	}
	public float getTotalPagado(){
		return 0;
	}

	public void agregarParticipacion(Participacion participacion) {
		participacion.getCaballo().setNumero(this.participaciones.size() + 1);
		participaciones.add(participacion);
	}

	public String getNombre() {
		return nombre;
	}

	public int getNumero() {
		return numero;
	}

	public EstadosCarrera getEstado() {
		return estado;
	}

	public Jornada getJornada() {
		return jornada;
	}

	public Participacion getGanador() {
		return ganador;
	}

	public ArrayList<Participacion> getParticipaciones() {
		return participaciones;
	}

	public Apuesta getApuesta() {
		return apuesta;
	}

	public void setNumero(int i) {
		this.numero = i;
	}

	public void setGanador(Participacion ganador2) {
		this.ganador = ganador2;
	}

	public void pagarApuestasGanadoras() {
		for(Apuesta a : ganador.getApuestas()){
			float premio = a.getMonto() * ganador.getDividendo();

			a.getJugador().acreditarSaldo(premio);
		}
	}

	public int getCantidadApuestas() {
		int total = 0;
		for(Participacion p : participaciones){
			total += p.getCantidadApiestas();
		}
		return total;
	}

}
