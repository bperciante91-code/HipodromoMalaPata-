package com.example.ObligatorioHipodromo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.ObligatorioHipodromo.modelo.Fachada;


@Configuration
public class ConfiguracionApp {

    //Crear un componente springboot para la fachada
    @Bean
    public Fachada fachada(){
        return Fachada.getInstance(); 
    }
}
