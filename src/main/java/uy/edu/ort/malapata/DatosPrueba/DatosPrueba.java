package uy.edu.ort.malapata.DatosPrueba;

import uy.edu.ort.malapata.Modelo.Fachada;

public class DatosPrueba {
    
    public static void cargar(){
        Fachada fachada = Fachada.getInstancia();
        try{

            System.out.println("Datos de prueba cargados exitosamente.");
        } catch (Exception e){
            System.out.println("Error al cargar datos de prueba: " + e.getMessage());
        }
    }
}
