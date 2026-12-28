package uy.edu.ort.malapata.Modelo;

public class Apuesta {

    private float monto;

    private Modalidad modalidad;

    public Modalidad getModalidad() {
        return modalidad;
    }

    private Participacion participacion;

    private Jugador jugador;

    // Lo que se le pagó al jugador; 0 si no ganó o la carrera no terminó
    private float premio;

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

    public float pagar() {
        premio = calculaPago();
        jugador.acreditarSaldo(premio);
        return premio;
    }

    public float getPremio() {
        return premio;
    }

    public float getMonto() {
        return monto;
    }

    public Participacion getParticipacion() {
        return participacion;
    }
}
