package com.example.Autentificacio_usuario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AutentificacioUsuarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(AutentificacioUsuarioApplication.class, args);
	}

}
