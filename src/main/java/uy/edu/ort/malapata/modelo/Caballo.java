package uy.edu.ort.malapata.Modelo;

public class Caballo {

    private int numero;
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public Caballo(String nombre) {
        this.nombre = nombre;
    }

    public void setNumero(int i) {
        this.numero = i;
    }

}
