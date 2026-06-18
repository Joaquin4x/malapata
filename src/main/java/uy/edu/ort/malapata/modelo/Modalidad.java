package uy.edu.ort.malapata.Modelo;

public abstract class Modalidad {

	private String nombre;

	public Modalidad(String nombre) {
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}
	
	public abstract float calcularCobro(Apuesta apuesta);
	public abstract float calculaPago(Apuesta apuesta);

}
