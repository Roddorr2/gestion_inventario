package com.upn.inv.controller;

import com.upn.inv.model.Proveedor;
import com.upn.inv.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @GetMapping
    public String listarProveedores(Model model) {
        model.addAttribute("proveedores", proveedorService.buscarTodos());
        return "proveedor/proveedor-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "proveedor/proveedor-form";
    }

    @PostMapping("/guardar")
    public String guardarProveedor(
            @Valid @ModelAttribute("proveedor") Proveedor proveedor,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "proveedor/proveedor-form";
        }

        try {
            if (proveedor.getIdProveedor() != null && proveedor.getIdProveedor() == 0) {
                proveedor.setIdProveedor(null);
            }
            proveedorService.guardar(proveedor);
            return "redirect:/proveedores";
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar el proveedor: " + e.getMessage());
            return "proveedor/proveedor-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Proveedor proveedor = proveedorService.buscarEntidadPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no encontrado: " + id));
        model.addAttribute("proveedor", proveedor);
        return "proveedor/proveedor-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProveedor(@PathVariable("id") Long id) {
        proveedorService.eliminarPorId(id);
        return "redirect:/proveedores";
    }
}
