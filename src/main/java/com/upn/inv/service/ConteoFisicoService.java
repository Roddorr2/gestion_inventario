package com.upn.inv.service;

import com.upn.inv.dto.ConteoFisicoDTO;
import com.upn.inv.model.ConteoFisico;
import com.upn.inv.repository.ConteoFisicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConteoFisicoService {

    @Autowired
    private ConteoFisicoRepository conteoFisicoRepository;

    public ConteoFisicoDTO convertirDTO(ConteoFisico c) {
        if (c == null) return null;

        String fechaStr = "";
        if (c.getFecha() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            fechaStr = c.getFecha().format(formatter);
        }

        return new ConteoFisicoDTO(
                c.getIdConteo(),
                c.getCantidadContada(),
                c.getCantidadSistema(),
                fechaStr,
                c.getProducto() != null ? c.getProducto().getIdProducto() : null,
                c.getProducto() != null ? c.getProducto().getNombre() : null,
                c.getProducto() != null ? c.getProducto().getCodigo() : null,
                c.getUsuario() != null ? c.getUsuario().getIdUsuario() : null,
                c.getUsuario() != null ? c.getUsuario().getNombreCompleto() : null
        );
    }

    @Transactional(readOnly = true)
    public List<ConteoFisicoDTO> buscarTodos() {
        List<ConteoFisico> conteos = conteoFisicoRepository.buscarTodosOrdenadoPorFechaDesc();
        List<ConteoFisicoDTO> dtos = new ArrayList<>();
        for (ConteoFisico c : conteos) {
            dtos.add(convertirDTO(c));
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public Optional<ConteoFisicoDTO> buscarPorId(Long id) {
        return conteoFisicoRepository.findById(id).map(this::convertirDTO);
    }

    @Transactional
    public ConteoFisicoDTO guardar(ConteoFisico conteo) {
        ConteoFisico guardado = conteoFisicoRepository.save(conteo);
        return convertirDTO(guardado);
    }
}
