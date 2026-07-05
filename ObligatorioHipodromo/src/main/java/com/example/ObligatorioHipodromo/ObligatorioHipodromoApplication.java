package com.example.ObligatorioHipodromo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.ObligatorioHipodromo.DatosDePrueba.DatosDePrueba;
import com.example.ObligatorioHipodromo.modelo.Fachada;

@SpringBootApplication
public class ObligatorioHipodromoApplication {

	public static void main(String[] args) throws Exception {
	
		DatosDePrueba.cargar(Fachada.getInstance());
		SpringApplication.run(ObligatorioHipodromoApplication.class, args);
	}

}
