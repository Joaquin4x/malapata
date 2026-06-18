package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class EstadoCarreraEstable extends EstadosCarrera {

    public EstadoCarreraEstable(Carrera carrera) {
        super(carrera);
    }

    @Override
    public void abrir() throws CarreraException {
        throw new CarreraException("La carrera ya está abierta.");
        
    }

    @Override
    public void cerrar() throws CarreraException {
        getCarrera().setEstado(new EstadoCarreraCerrada(getCarrera()));
    }

    @Override
    public void finalizar(Participacion participacion) throws CarreraException {
        throw new CarreraException("La carrera debe cerrarse primero.");
    }

    @Override
    public String getNombre() {
        return "Estable";
    }
    
}
