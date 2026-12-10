package com.example.NutreAppBack2.controllers.despensa;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.NutreAppBack2.models.despensa.AlertaVencimiento;
import com.example.NutreAppBack2.services.despensa.AlertaVencimientoServicio;

@RestController
@RequestMapping("/api/alertas-vencimiento")
public class AlertaVencimientoControlador {

    @Autowired
    private AlertaVencimientoServicio servicio;

    @GetMapping
    public ResponseEntity<List<AlertaVencimiento>> buscarTodos() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlertaVencimiento> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlertaVencimiento> modificar(@PathVariable UUID id,
            @RequestBody AlertaVencimiento datos) {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        servicio.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/buscar/leida")
    public ResponseEntity<List<AlertaVencimiento>> buscarPorLeidaFalse() {
        return ResponseEntity.status(HttpStatus.OK).body(servicio.buscarPorLeidaFalse());
    }

    @GetMapping("/buscar/dias-restantes")
    public ResponseEntity<List<AlertaVencimiento>> buscarPorDíasRestantes(
            @RequestParam("dias") Integer días) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(servicio.buscarPorDíasRestantesLessThanEqual(días));
    }

    @GetMapping("/buscar/item-despensa")
    public ResponseEntity<List<AlertaVencimiento>> buscarPorÍtemDespensa(
            @RequestParam("idItemDespensa") UUID idÍtemDespensa) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(servicio.buscarPorÍtemDespensaIdOrderByFechaAlertaDesc(idÍtemDespensa));
    }

}