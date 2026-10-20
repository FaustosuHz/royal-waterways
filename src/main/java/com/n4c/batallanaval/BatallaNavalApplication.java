package com.n4c.batallanaval;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatallaNavalApplication {

	public static void main(String[] args) {
		DatosPrueba.cargar();
		SpringApplication.run(BatallaNavalApplication.class, args);
	}

}
