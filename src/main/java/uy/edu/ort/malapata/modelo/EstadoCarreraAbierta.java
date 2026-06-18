package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class EstadoCarreraAbierta extends EstadosCarrera {

    public EstadoCarreraAbierta(Carrera carrera) {
        super(carrera);
    }

    @Override
    public void abrir() throws CarreraException {
        throw new CarreraException("La carrera ya está abierta");
    }

    @Override
    public void cerrar() throws CarreraException {
       throw new CarreraException("No se puede cerrar una carrera abierta");
    }

    @Override
    public void finalizar(Participacion participacion) throws CarreraException {
        throw new CarreraException("No se puede finalizar una carrera abierta");
    }

    @Override
    public String getNombre() {
        return "Abierta";
    }

}