package com.upn.inv.repository;

import com.upn.inv.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @Query("SELECT p FROM Producto p WHERE p.codigo = :codigo")
    Optional<Producto> buscarPorCodigo(@Param("codigo") String codigo);
}
