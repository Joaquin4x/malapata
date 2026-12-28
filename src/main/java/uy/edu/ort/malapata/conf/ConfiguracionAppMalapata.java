package uy.edu.ort.malapata.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import uy.edu.ort.malapata.Modelo.Fachada;

@Configuration
public class ConfiguracionAppMalapata implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new InterceptorAdmin()).addPathPatterns("/admin/**");
    }

    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}
