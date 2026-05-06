package uy.edu.ort.malapata.modelo;

public class Apuesta {
    private double monto;
    private double pagoFinal;
    
    public Apuesta(double monto, double pagoFinal) {
        this.monto = monto;
        this.pagoFinal = pagoFinal;
    }

    public double getMonto() {
        return monto;
    }

    public double getPagoFinal() {
        return pagoFinal;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setPagoFinal(double pagoFinal) {
        this.pagoFinal = pagoFinal;
    }
}
