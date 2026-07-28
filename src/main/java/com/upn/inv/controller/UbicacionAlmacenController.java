package com.upn.inv.controller;

import com.upn.inv.model.UbicacionAlmacen;
import com.upn.inv.service.UbicacionAlmacenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ubicaciones")
public class UbicacionAlmacenController {

    @Autowired
    private UbicacionAlmacenService ubicacionAlmacenService;

    @GetMapping
    public String listarUbicaciones(Model model) {
        model.addAttribute("ubicaciones", ubicacionAlmacenService.buscarTodos());
        return "ubicacion/ubicacion-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("ubicacion", new UbicacionAlmacen());
        return "ubicacion/ubicacion-form";
    }

    @PostMapping("/guardar")
    public String guardarUbicacion(
            @Valid @ModelAttribute("ubicacion") UbicacionAlmacen ubicacion,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "ubicacion/ubicacion-form";
        }

        try {
            if (ubicacion.getIdUbicacion() != null && ubicacion.getIdUbicacion() == 0) {
                ubicacion.setIdUbicacion(null);
            }
            ubicacionAlmacenService.guardar(ubicacion);
            return "redirect:/ubicaciones";
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar la ubicación: " + e.getMessage());
            return "ubicacion/ubicacion-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        UbicacionAlmacen ubicacion = ubicacionAlmacenService.buscarEntidadPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Ubicación no encontrada: " + id));
        model.addAttribute("ubicacion", ubicacion);
        return "ubicacion/ubicacion-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUbicacion(@PathVariable("id") Long id) {
        ubicacionAlmacenService.eliminarPorId(id);
        return "redirect:/ubicaciones";
    }
}
