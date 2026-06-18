package uy.edu.ort.malapata.Modelo;

public class Apuesta {

    private float monto;

    private Modalidad modalidad;

    public Modalidad getModalidad() {
        return modalidad;
    }

    private Participacion participacion;

    private Jugador jugador;

    public Apuesta(float monto, Modalidad modalidad, Participacion participacion, Jugador jugador) {
        this.monto = monto;
        this.modalidad = modalidad;
        this.participacion = participacion;
        this.jugador = jugador;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public float calcularCobro() {
        return modalidad.calcularCobro(this);
    }

    public float calculaPago() {
        return modalidad.calculaPago(this);
    }

    public float getMonto() {
        return monto;
    }

    public Participacion getParticipacion() {
        return participacion;
    }
}
