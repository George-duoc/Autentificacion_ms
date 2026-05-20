package com.example.Autentificacio_usuario.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AutentiResponse {

    private String nombre;
    private String contrasenia;

    public AutentiResponse(String nombre, boolean b) {
    }
}
