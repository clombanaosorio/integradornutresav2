package com.example.NutreAppBack2.validations.despensa;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AlertaVencimientoValidacion {

    public void validarMensaje(String mensaje) {
        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El mensaje de la alerta es obligatorio.");
        }
        if (mensaje.trim().length() < 10 || mensaje.trim().length() > 200) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El mensaje de la alerta debe tener entre 10 y 200 caracteres.");
        }
    }

    public void validarDíasRestantes(Integer díasRestantes) {
        if (díasRestantes == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los días restantes son obligatorios.");
        }
        if (díasRestantes < 0 || díasRestantes > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Los días restantes deben estar entre 0 y 30.");
        }
    }

}