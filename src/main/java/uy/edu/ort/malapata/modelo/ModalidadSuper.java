package uy.edu.ort.malapata.Modelo;

public class ModalidadSuper extends Modalidad {

    public ModalidadSuper() {
        super("Super");
    }

    @Override
    public float calcularCobro(Apuesta apuesta) {
        return apuesta.getMonto() * 2f;
    }

    @Override
    public float calculaPago(Apuesta apuesta) {
        float dividendo = apuesta.getParticipacion().getDividendo();

        int muliplicador = dividendo > 2 ? 3 : 4;
        return apuesta.getMonto() * dividendo * muliplicador;
    }
}
