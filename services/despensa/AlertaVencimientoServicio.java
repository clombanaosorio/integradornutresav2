package com.example.NutreAppBack2.services.despensa;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.despensa.AlertaVencimiento;
import com.example.NutreAppBack2.repositories.despensa.IAlertaVencimientoRepositorio;
import com.example.NutreAppBack2.validations.despensa.AlertaVencimientoValidacion;

@Service
public class AlertaVencimientoServicio {

    @Autowired
    private IAlertaVencimientoRepositorio repositorio;

    @Autowired
    private AlertaVencimientoValidacion validacion;

    public List<AlertaVencimiento> buscarTodos() {
        return repositorio.findAll();
    }

    public AlertaVencimiento buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una alerta de vencimiento con el id " + id + "."));
    }

}