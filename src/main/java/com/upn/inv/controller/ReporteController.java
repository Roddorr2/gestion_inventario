package com.upn.inv.controller;

import com.upn.inv.dto.ReporteDTO;
import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.model.Reporte;
import com.upn.inv.model.Usuario;
import com.upn.inv.service.ProductoService;
import com.upn.inv.service.ReporteService;
import com.upn.inv.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarReportes(Model model) {
        model.addAttribute("reportes", reporteService.buscarTodos());
        return "reporte/reporte-lista";
    }

    @PostMapping("/generar")
    public String generarReporte(
            @RequestParam("tipo") String tipo,
            HttpSession session,
            Model model) {

        try {
            UsuarioDTO loggedUser = (UsuarioDTO) session.getAttribute("usuarioLogueado");
            Usuario usuario = usuarioService.buscarEntidadPorId(loggedUser.getIdUsuario())
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no válido"));

            Reporte reporte = new Reporte();
            reporte.setTipo(tipo);
            reporte.setUsuario(usuario);
            ReporteDTO reporteDTO = reporteService.guardar(reporte);

            // Cargar datos según el tipo de reporte
            if ("STOCK_MINIMO".equals(tipo)) {
                // Filtrar productos con stock crítico
                model.addAttribute("productos", productoService.buscarTodosEntidades().stream()
                        .filter(p -> p.getStockActual() < p.getStockMinimo())
                        .toList());
                model.addAttribute("reporteNombre", "Productos con Stock por Debajo del Mínimo");
            } else if ("VALORIZACION".equals(tipo)) {
                // Todos los productos
                model.addAttribute("productos", productoService.buscarTodosEntidades());
                
                double totalValor = productoService.buscarTodosEntidades().stream()
                        .mapToDouble(p -> p.getStockActual() * p.getPrecioUnitario())
                        .sum();
                
                double totalValorConIgv = totalValor * 1.18;

                model.addAttribute("totalValor", totalValor);
                model.addAttribute("totalValorConIgv", totalValorConIgv);
                model.addAttribute("reporteNombre", "Valorización Total del Inventario");
            }

            model.addAttribute("reporte", reporteDTO);
            return "reporte/reporte-ver";
        } catch (Exception e) {
            model.addAttribute("error", "Error al generar reporte: " + e.getMessage());
            model.addAttribute("reportes", reporteService.buscarTodos());
            return "reporte/reporte-lista";
        }
    }
}
