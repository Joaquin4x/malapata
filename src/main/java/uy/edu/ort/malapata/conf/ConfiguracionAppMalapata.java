package uy.edu.ort.malapata.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import uy.edu.ort.malapata.Modelo.Fachada;

@Configuration
public class ConfiguracionAppMalapata {
    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}
