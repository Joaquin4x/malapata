package uy.edu.ort.malapata.dto;

import uy.edu.ort.malapata.Modelo.Participacion;

public class DtoParticipacionDetalle {
    public int numeroCaballo;

    public String nombreCaballo;

    public float dividendo;

    public float totalApostado;

    public int cantidadApuestas;

    public DtoParticipacionDetalle(Participacion p){
        this.numeroCaballo = p.getCaballo().getNumero();
        this.nombreCaballo = p.getCaballo().getNombre();
        this.dividendo = p.getDividendo();
        this.totalApostado = p.getTotalApostado();
        this.cantidadApuestas = p.getCantidadApiestas();
    }
}
