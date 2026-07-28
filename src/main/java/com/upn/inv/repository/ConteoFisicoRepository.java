package com.upn.inv.repository;

import com.upn.inv.model.ConteoFisico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConteoFisicoRepository extends JpaRepository<ConteoFisico, Long> {

    @Query("SELECT c FROM ConteoFisico c ORDER BY c.fecha DESC")
    List<ConteoFisico> buscarTodosOrdenadoPorFechaDesc();
}
