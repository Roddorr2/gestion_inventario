package com.upn.inv.controller;

import com.upn.inv.model.Categoria;
import com.upn.inv.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.buscarTodos());
        return "categoria/categoria-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoria/categoria-form";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(
            @Valid @ModelAttribute("categoria") Categoria categoria,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "categoria/categoria-form";
        }

        try {
            if (categoria.getIdCategoria() != null && categoria.getIdCategoria() == 0) {
                categoria.setIdCategoria(null);
            }
            categoriaService.guardar(categoria);
            return "redirect:/categorias";
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar la categoría: " + e.getMessage());
            return "categoria/categoria-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Categoria categoria = categoriaService.buscarEntidadPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada: " + id));
        model.addAttribute("categoria", categoria);
        return "categoria/categoria-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable("id") Long id) {
        categoriaService.eliminarPorId(id);
        return "redirect:/categorias";
    }
}
