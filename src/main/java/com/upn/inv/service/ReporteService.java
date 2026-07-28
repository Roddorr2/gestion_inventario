package com.upn.inv.service;

import com.upn.inv.dto.ReporteDTO;
import com.upn.inv.model.Reporte;
import com.upn.inv.repository.ReporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReporteService {

    @Autowired
    private ReporteRepository reporteRepository;

    public ReporteDTO convertirDTO(Reporte r) {
        if (r == null) return null;

        String fechaStr = "";
        if (r.getFechaGeneracion() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            fechaStr = r.getFechaGeneracion().format(formatter);
        }

        return new ReporteDTO(
                r.getIdReporte(),
                r.getTipo(),
                fechaStr,
                r.getUsuario() != null ? r.getUsuario().getIdUsuario() : null,
                r.getUsuario() != null ? r.getUsuario().getNombreCompleto() : null
        );
    }

    public List<ReporteDTO> buscarTodos() {
        List<Reporte> reportes = reporteRepository.buscarTodosOrdenadoPorFechaGeneracionDesc();
        List<ReporteDTO> dtos = new ArrayList<>();
        for (Reporte r : reportes) {
            dtos.add(convertirDTO(r));
        }
        return dtos;
    }

    public Optional<ReporteDTO> buscarPorId(Long id) {
        return reporteRepository.findById(id).map(this::convertirDTO);
    }

    public ReporteDTO guardar(Reporte reporte) {
        Reporte guardado = reporteRepository.save(reporte);
        return convertirDTO(guardado);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        reporteRepository.deleteById(id);
    }
}
