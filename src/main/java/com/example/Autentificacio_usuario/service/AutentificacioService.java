package com.example.Autentificacio_usuario.service;

import com.example.Autentificacio_usuario.client.AutentiUserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AutentificacioService {

    @Autowired
    private AutentiUserClient usuarioClient;

    public boolean validarLogin(String nombreIntroducido, String contraseniaIntroducida) {
        try {
            // Feign realiza la petición HTTP POST al microservicio de usuarios
            ResponseEntity<Object> respuesta = usuarioClient.validarUsuario(nombreIntroducido, contraseniaIntroducida);

            // Si el código es 200 OK significa que las credenciales son correctas y el usuario existe
            if (respuesta.getStatusCode().is2xxSuccessful()) {
                return true;
            }
        } catch (Exception e) {
            // Si las credenciales no coinciden, saltará aquí debido al 401 Unauthorized
            System.out.println("Credenciales inválidas o error de conexión: " + e.getMessage());
        }
        return false;
    }
}