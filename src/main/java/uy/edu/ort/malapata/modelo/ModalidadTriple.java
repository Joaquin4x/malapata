package uy.edu.ort.malapata.Modelo;

public class ModalidadTriple extends Modalidad {

    public ModalidadTriple() {
        super("Triple");
    }

    @Override
    public float calcularCobro(Apuesta apuesta) {
        return apuesta.getMonto() * 1.5f;
    }

    @Override
    public float calculaPago(Apuesta apuesta) {
        float multiplicador = 2f;

        if(apuesta.getParticipacion()
            .getTotalApostado() >= 100000)
            multiplicador = 3f;

        return apuesta.getMonto() * 
               apuesta.getParticipacion().getDividendo() * multiplicador;
    }

}
