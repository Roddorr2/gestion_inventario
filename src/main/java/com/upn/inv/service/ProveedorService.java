package com.upn.inv.service;

import com.upn.inv.dto.ProveedorDTO;
import com.upn.inv.model.Proveedor;
import com.upn.inv.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    public ProveedorDTO convertirDTO(Proveedor proveedor) {
        if (proveedor == null) return null;
        return new ProveedorDTO(
                proveedor.getIdProveedor(),
                proveedor.getNombre(),
                proveedor.getRuc(),
                proveedor.getDireccion(),
                proveedor.getTelefono(),
                proveedor.getCorreo()
        );
    }

    @Transactional(readOnly = true)
    public List<ProveedorDTO> buscarTodos() {
        List<Proveedor> proveedores = proveedorRepository.findAll();
        List<ProveedorDTO> dtos = new ArrayList<>();
        for (Proveedor p : proveedores) {
            dtos.add(convertirDTO(p));
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public Optional<ProveedorDTO> buscarPorId(Long id) {
        return proveedorRepository.findById(id).map(this::convertirDTO);
    }

    @Transactional(readOnly = true)
    public Optional<Proveedor> buscarEntidadPorId(Long id) {
        return proveedorRepository.findById(id);
    }

    @Transactional
    public ProveedorDTO guardar(Proveedor proveedor) {
        Proveedor guardado = proveedorRepository.save(proveedor);
        return convertirDTO(guardado);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        proveedorRepository.deleteById(id);
    }
}
