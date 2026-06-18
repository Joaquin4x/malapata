package uy.edu.ort.malapata.dto;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.malapata.Modelo.Apuesta;

public class DtoPanelJugador {

    private String nombreCompleto;
    private double saldoActual;
    private double montoTotalApostado;
    private double montoTotalGanado;

    private ArrayList<DtoCarreraApuesta> carreras;
    private ArrayList<DtoApuestaJugador> apuestas;
    private ArrayList<DtoModalidad> tipoApuesta;

    public DtoPanelJugador(
            String nombreCompleto,
            double saldoActual,
            double montoTotalApostado,
            double montoTotalGanado,
            ArrayList<DtoModalidad> tiposApuesta,
            ArrayList<DtoCarreraApuesta> carreras,
            ArrayList<DtoApuestaJugador> apuestas) {

        this.nombreCompleto = nombreCompleto;
        this.saldoActual = saldoActual;
        this.montoTotalApostado = montoTotalApostado;
        this.montoTotalGanado = montoTotalGanado;
        this.tipoApuesta = tiposApuesta;
        this.carreras = carreras;
        this.apuestas = apuestas;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public double getMontoTotalApostado() {
        return montoTotalApostado;
    }

    public double getMontoTotalGanado() {
        return montoTotalGanado;
    }

    public ArrayList<DtoModalidad> getTipoApuestas() {
        return tipoApuesta;
    }

    public ArrayList<DtoCarreraApuesta> getCarreras() {
        return carreras;
    }

    public ArrayList<DtoApuestaJugador> getApuestas() {
        return apuestas;
    }
}