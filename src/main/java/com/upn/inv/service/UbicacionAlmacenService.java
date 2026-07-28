package com.upn.inv.service;

import com.upn.inv.dto.UbicacionAlmacenDTO;
import com.upn.inv.model.UbicacionAlmacen;
import com.upn.inv.repository.UbicacionAlmacenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UbicacionAlmacenService {

    @Autowired
    private UbicacionAlmacenRepository ubicacionAlmacenRepository;

    public UbicacionAlmacenDTO convertirDTO(UbicacionAlmacen ubicacion) {
        if (ubicacion == null) return null;
        return new UbicacionAlmacenDTO(
                ubicacion.getIdUbicacion(),
                ubicacion.getZona(),
                ubicacion.getEstante(),
                ubicacion.getNivel()
        );
    }

    @Transactional(readOnly = true)
    public List<UbicacionAlmacenDTO> buscarTodos() {
        List<UbicacionAlmacen> ubicaciones = ubicacionAlmacenRepository.findAll();
        List<UbicacionAlmacenDTO> dtos = new ArrayList<>();
        for (UbicacionAlmacen u : ubicaciones) {
            dtos.add(convertirDTO(u));
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public Optional<UbicacionAlmacenDTO> buscarPorId(Long id) {
        return ubicacionAlmacenRepository.findById(id).map(this::convertirDTO);
    }

    @Transactional(readOnly = true)
    public Optional<UbicacionAlmacen> buscarEntidadPorId(Long id) {
        return ubicacionAlmacenRepository.findById(id);
    }

    @Transactional
    public UbicacionAlmacenDTO guardar(UbicacionAlmacen ubicacion) {
        UbicacionAlmacen guardada = ubicacionAlmacenRepository.save(ubicacion);
        return convertirDTO(guardada);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        ubicacionAlmacenRepository.deleteById(id);
    }
}
