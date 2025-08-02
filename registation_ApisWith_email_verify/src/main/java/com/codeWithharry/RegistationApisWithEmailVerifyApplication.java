package com.codeWithharry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("com.codeWithharry.entitie")
public class RegistationApisWithEmailVerifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegistationApisWithEmailVerifyApplication.class, args);
	}

}
