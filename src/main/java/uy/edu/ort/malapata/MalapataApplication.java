package uy.edu.ort.malapata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import uy.edu.ort.malapata.DatosPrueba.DatosPrueba;

@SpringBootApplication
public class MalapataApplication {

	public static void main(String[] args) {
		DatosPrueba.cargar();
		SpringApplication.run(MalapataApplication.class, args);
	}

}
