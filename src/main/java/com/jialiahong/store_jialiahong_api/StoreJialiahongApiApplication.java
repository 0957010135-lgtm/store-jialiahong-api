package com.jialiahong.store_jialiahong_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de arranque de la aplicacion.
 * Expone las APIs REST de Clientes y Facturacion para
 * la empresa Store "Jia Lia Hong".
 */
@SpringBootApplication
public class StoreJialiahongApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(StoreJialiahongApiApplication.class, args);
	}

}
