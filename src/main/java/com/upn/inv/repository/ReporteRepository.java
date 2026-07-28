package com.upn.inv.repository;

import com.upn.inv.model.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Long> {

    @Query("SELECT r FROM Reporte r ORDER BY r.fechaGeneracion DESC")
    List<Reporte> buscarTodosOrdenadoPorFechaGeneracionDesc();
}
