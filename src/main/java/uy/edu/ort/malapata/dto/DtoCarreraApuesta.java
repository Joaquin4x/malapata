package uy.edu.ort.malapata.dto;

import java.util.List;

import uy.edu.ort.malapata.Modelo.EstadosCarrera;

public class DtoCarreraApuesta {

	private int id;

	private String nombre;

	private int numero;

	private EstadosCarrera estado;

	private List<DtoCaballoCarrera> caballo;

}
