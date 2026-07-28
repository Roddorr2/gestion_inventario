package com.upn.inv.repository;

import com.upn.inv.model.UbicacionAlmacen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UbicacionAlmacenRepository extends JpaRepository<UbicacionAlmacen, Long> {
}
