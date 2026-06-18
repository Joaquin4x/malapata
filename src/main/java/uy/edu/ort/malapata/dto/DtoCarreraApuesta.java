package uy.edu.ort.malapata.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoCarreraApuesta {



    private int id;

	private String nombre;

	private int numero;

	private String estado;

	private LocalDate fecha;

	private ArrayList<DtoCaballoCarrera> caballos;

	 public DtoCarreraApuesta(
            int id,
            int numero,
            String nombre,
            String estado,
            LocalDate fecha,
            ArrayList<DtoCaballoCarrera> caballos) {

        this.id = id;
        this.numero = numero;
        this.nombre = nombre;
        this.estado = estado;
        this.fecha = fecha;
        this.caballos = caballos;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public List<DtoCaballoCarrera> getCaballos() {
        return caballos;
    }

}
