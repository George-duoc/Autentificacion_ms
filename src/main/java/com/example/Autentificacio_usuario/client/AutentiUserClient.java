package com.example.Autentificacio_usuario.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "usuarios-ms", url = "http://localhost:8085/api/usuarios")
public interface AutentiUserClient {

    // Para validar que el usuario contenga un nombre y contraseña
    @PostMapping("/validar")
    ResponseEntity<Object> validarUsuario(@RequestParam("nombre") String nombre, @RequestParam("contrasenia") String contrasenia);

}