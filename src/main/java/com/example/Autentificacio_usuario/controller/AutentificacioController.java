package com.example.Autentificacio_usuario.controller;

import com.example.Autentificacio_usuario.dtos.AutentiRequest;
import com.example.Autentificacio_usuario.dtos.AutentiResponse;
import com.example.Autentificacio_usuario.service.AutentificacioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/autenticacion")
public class AutentificacioController {

    @Autowired
    private AutentificacioService autentificacioService;

    @PostMapping("/autenti")
    public ResponseEntity<AutentiResponse> login(@RequestBody AutentiRequest request) {
        // Obtenemos los valores de texto del DTO y validamos que pida el nombre y contraseña
        boolean esValido = autentificacioService.validarLogin(request.getNombre(), request.getContrasenia());
        if (esValido) {
            return ResponseEntity.ok(new AutentiResponse("¡Autenticación exitosa! Bienvenido.", true));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AutentiResponse("Nombre de usuario o contraseña incorrectos", false));
        }
    }

    @GetMapping("/api/pagos/usuario/{id}")
    Object obtenerPagoPorUsuarioId(@PathVariable("id") Long id) {
        return null;
    }
}