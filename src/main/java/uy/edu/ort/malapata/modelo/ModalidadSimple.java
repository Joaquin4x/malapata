package uy.edu.ort.malapata.Modelo;

public class ModalidadSimple extends Modalidad {
    
    public ModalidadSimple() {
        super("Simple");
    }

    @Override
    public float calcularCobro(Apuesta apuesta) {
        return apuesta.getMonto();
    }

    @Override
    public float calculaPago(Apuesta apuesta) {
        return apuesta.getMonto() * 
               apuesta.getParticipacion().getDividendo();
    }
}
