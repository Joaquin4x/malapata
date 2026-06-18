package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class EstadoCarreraFinalizada extends EstadosCarrera {

    public EstadoCarreraFinalizada(Carrera carrera) {
        super(carrera);
    }

    @Override
    public void abrir() throws CarreraException {
        throw new CarreraException("La carrera ya finalizó");
    }

    @Override
    public void cerrar() throws CarreraException {
        throw new CarreraException("La carrera ya finalizó");
    }

    @Override
    public void finalizar(Participacion ganador) throws CarreraException {
        throw new CarreraException("La carrera ya está finalizada");
    }

    @Override
    public String getNombre() {
        return "Finalizada";
    }

}
