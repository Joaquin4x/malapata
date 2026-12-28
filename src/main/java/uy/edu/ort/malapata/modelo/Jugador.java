package uy.edu.ort.malapata.Modelo;

import java.util.ArrayList;

import uy.edu.ort.malapata.excepciones.ApuestaException;

public class Jugador extends Usuario implements ObservadorCarrera {

	private static int ultimoId = 0;

	private int id;

	private float saldo;

	private ArrayList<Apuesta> apuestas;

	private ArrayList<String> notificaciones = new ArrayList<>();

	@Override
	public void actualizar(Carrera carrera) {
		float cobrado = 0;
		for (Apuesta a : carrera.getGanador().getApuestas()) {
			if (a.getJugador() == this) {
				cobrado += a.getPremio();
			}
		}
		notificaciones.add("Finalizó " + carrera.getNombre() + ": ganó "
				+ carrera.getGanador().getCaballo().getNombre() + ". "
				+ (cobrado > 0 ? String.format("Cobraste $%.2f.", cobrado) : "Esta vez no acertaste."));
	}


	public ArrayList<String> getNotificaciones() {
		return notificaciones;
	}

	public void setApuestas(ArrayList<Apuesta> apuestas) {
		this.apuestas = apuestas;
	}

	public ArrayList<Apuesta> getApuestas() {
		return apuestas;
	}

	public Jugador(String username, String pass, String nombreCompleto) {
		super(username, pass, nombreCompleto);
		this.id = ++ultimoId;
		this.apuestas = new ArrayList<>();
	}

	public void acreditarSaldo(float premio) {
		saldo += premio;
	}

	public void debitarSaldo(float monto) throws ApuestaException {
		if (monto > saldo) {
			throw new ApuestaException("Saldo insuficiente.");
		}
		saldo -= monto;
	}

	public int getId() {
		return id;
	}

	public float getSaldo() {
		return saldo;
	}

	public ArrayList<Apuesta> getApuesta() {
		return apuestas;
	}

	public float getMontoTotalApostado() {
		float total = 0;
		for (Apuesta a : apuestas) {
			total += a.getMonto();
		}
		return total;
	}

	public float getMontoTotalGanado() {

		float total = 0;

		for (Apuesta a : apuestas) {
			total += a.getPremio();
		}

		return total;
	}

	public void agregarApuesta(Apuesta apuesta) {
		apuestas.add(apuesta);
	}
}
