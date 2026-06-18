package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class EstadoCarreraCerrada extends EstadosCarrera {

    public EstadoCarreraCerrada(Carrera carrera) {
        super(carrera);
    }

    @Override
    public void abrir() throws CarreraException {
        throw new CarreraException("No se puede abrir una carrera cerrada");
    }

    @Override
    public void cerrar() throws CarreraException {
        throw new CarreraException("La carrera ya está cerrada");
    }

    @Override
    public void finalizar(Participacion ganador) throws CarreraException {
        getCarrera().setGanador(ganador);
        getCarrera().setEstado(new EstadoCarreraFinalizada(getCarrera()));
    }

    @Override
    public String getNombre() {
        return "Cerrada";
    }

}
