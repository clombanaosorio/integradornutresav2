package com.example.NutreAppBack2.repositories.despensa;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NutreAppBack2.models.despensa.AlertaVencimiento;

@Repository
public interface IAlertaVencimientoRepositorio extends JpaRepository<AlertaVencimiento, UUID> {

    List<AlertaVencimiento> findByLeidaFalse();

    List<AlertaVencimiento> findByDíasRestantesLessThanEqual(Integer días);

    List<AlertaVencimiento> findByÍtemDespensaIdOrderByFechaAlertaDesc(UUID idÍtemDespensa);

}