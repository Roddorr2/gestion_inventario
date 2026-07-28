package com.upn.inv.service;

import com.upn.inv.dto.MovimientoInventarioDTO;
import com.upn.inv.model.MovimientoInventario;
import com.upn.inv.repository.MovimientoInventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovimientoInventarioService {

    @Autowired
    private MovimientoInventarioRepository movimientoRepository;

    public MovimientoInventarioDTO convertirDTO(MovimientoInventario m) {
        if (m == null) return null;
        
        String fechaStr = "";
        if (m.getFecha() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            fechaStr = m.getFecha().format(formatter);
        }

        MovimientoInventarioDTO dto = new MovimientoInventarioDTO(
                m.getIdMovimiento(),
                m.getTipoMovimiento() != null ? m.getTipoMovimiento().name() : null,
                m.getCantidad(),
                fechaStr,
                m.getMotivo(),
                m.getProducto() != null ? m.getProducto().getNombre() : null,
                m.getProveedor() != null ? m.getProveedor().getNombre() : null,
                m.getUsuario() != null ? m.getUsuario().getNombreCompleto() : null
        );

        if (m.getProducto() != null) {
            dto.setIdProducto(m.getProducto().getIdProducto());
            dto.setProductoCodigo(m.getProducto().getCodigo());
        }
        if (m.getProveedor() != null) {
            dto.setIdProveedor(m.getProveedor().getIdProveedor());
        }
        if (m.getUsuario() != null) {
            dto.setIdUsuario(m.getUsuario().getIdUsuario());
        }

        return dto;
    }

    @Transactional(readOnly = true)
    public List<MovimientoInventarioDTO> buscarTodos() {
        List<MovimientoInventario> movimientos = movimientoRepository.buscarTodosOrdenadoPorFechaDesc();
        List<MovimientoInventarioDTO> dtos = new ArrayList<>();
        for (MovimientoInventario m : movimientos) {
            dtos.add(convertirDTO(m));
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public Optional<MovimientoInventarioDTO> buscarPorId(Long id) {
        return movimientoRepository.findById(id).map(this::convertirDTO);
    }

    @Transactional
    public MovimientoInventarioDTO guardar(MovimientoInventario movimiento) {
        MovimientoInventario guardado = movimientoRepository.save(movimiento);
        return convertirDTO(guardado);
    }
}
