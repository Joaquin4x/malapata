package uy.edu.ort.malapata.modelo;

public class Participacion {
    
    private int numero;
    private double dividendo;

    public Participacion(int numero, double dividendo) {
        this.numero = numero;
        this.dividendo = dividendo;
    }

    public int getNumero() {
        return numero;
    }

    public double getDividendo() {
        return dividendo;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setDividendo(double dividendo) {
        this.dividendo = dividendo;
    }

}
