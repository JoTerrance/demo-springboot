package com.iespabloserrano.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		booleanMethod();
		if (false) {
			System.out.println("hola");
		}
	}

	public static Boolean booleanMethod() {
		return null;
	}

}
