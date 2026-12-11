package com.n4c.batallanaval;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatallaNavalApplication {

	public static void main(String[] args) throws BatallaNavalException {
		DatosPrueba.cargar();
		SpringApplication.run(BatallaNavalApplication.class, args);
	}

}
