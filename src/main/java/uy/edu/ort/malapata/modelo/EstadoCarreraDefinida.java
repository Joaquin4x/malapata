package uy.edu.ort.malapata.Modelo;

import uy.edu.ort.malapata.excepciones.CarreraException;

public class EstadoCarreraDefinida extends EstadosCarrera {

    public EstadoCarreraDefinida(Carrera carrera) {
        super(carrera);
    }

    @Override
    public void abrir() throws CarreraException {
        if (getCarrera().getParticipaciones().size() < 2) {
            throw new CarreraException("La carrera no está definida correctamente.");
        }
        getCarrera().setEstado(new EstadoCarreraAbierta(getCarrera()));
    }

    @Override
    public void cerrar() throws CarreraException {
        throw new CarreraException("No se puede cerrar una carrera definida");
    }

    @Override
    public void finalizar(Participacion participacion) throws CarreraException {
        throw new CarreraException("No se puede finalizar una carrera definida");
    }

    @Override
    public String getNombre() {
        return "Definida";
    }

}
