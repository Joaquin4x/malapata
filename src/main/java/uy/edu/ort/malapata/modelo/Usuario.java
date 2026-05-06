package uy.edu.ort.malapata.modelo;

public abstract class Usuario {
    private String nombre;
    private String contraseña;
    private String nombreCompleto;

    public Usuario(String nombre, String contraseña, String nombreCompleto) {
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.nombreCompleto = nombreCompleto;
    }

    // Getters and setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    
}   