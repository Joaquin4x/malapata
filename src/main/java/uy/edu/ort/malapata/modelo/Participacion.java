package uy.edu.ort.malapata.Modelo;
public class Participacion {

	private float dividendo;

	private float totalApostado;

	private Caballo caballo;

	public Caballo getCaballo() {
		return caballo;
	}

	private Apuesta[] apuesta;

	public Participacion(Caballo caballo) {
		this.caballo = caballo;
	}

}
