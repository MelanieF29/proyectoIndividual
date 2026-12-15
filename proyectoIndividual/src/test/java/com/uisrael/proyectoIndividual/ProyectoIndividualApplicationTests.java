package com.uisrael.proyectoIndividual;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.proyectoIndividual.infraestructura.persistencia.jpa.CategoriaEntity;

@SpringBootTest
class ProyectoIndividualApplicationTests {

	@Test
	void contextLoads() {
		
		CategoriaEntity categoria = new CategoriaEntity();
        categoria.setNombre("Iluminación LED");
        categoria.setDescription("Faros LED, neblineros y barras automotrices");
	}

}
