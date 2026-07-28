package com.upn.inv.controller;

import com.upn.inv.model.Producto;
import com.upn.inv.service.CategoriaService;
import com.upn.inv.service.ProductoService;
import com.upn.inv.service.UbicacionAlmacenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private UbicacionAlmacenService ubicacionService;

    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.buscarTodos());
        return "producto/producto-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.buscarTodos());
        model.addAttribute("ubicaciones", ubicacionService.buscarTodos());
        return "producto/producto-form";
    }

    @PostMapping("/guardar")
    public String guardarProducto(
            @Valid @ModelAttribute("producto") Producto producto,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("categorias", categoriaService.buscarTodos());
            model.addAttribute("ubicaciones", ubicacionService.buscarTodos());
            return "producto/producto-form";
        }

        try {
            if (producto.getIdProducto() != null && producto.getIdProducto() == 0) {
                producto.setIdProducto(null);
            }
            
            if (producto.getCategoria() != null && producto.getCategoria().getIdCategoria() != null) {
                producto.setCategoria(categoriaService.buscarEntidadPorId(producto.getCategoria().getIdCategoria()).orElse(null));
            }
            if (producto.getUbicacion() != null && producto.getUbicacion().getIdUbicacion() != null) {
                producto.setUbicacion(ubicacionService.buscarEntidadPorId(producto.getUbicacion().getIdUbicacion()).orElse(null));
            }

            productoService.guardar(producto);
            return "redirect:/productos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar el producto: " + e.getMessage());
            model.addAttribute("categorias", categoriaService.buscarTodos());
            model.addAttribute("ubicaciones", ubicacionService.buscarTodos());
            return "producto/producto-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model) {
        Producto producto = productoService.buscarEntidadPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + id));
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.buscarTodos());
        model.addAttribute("ubicaciones", ubicacionService.buscarTodos());
        return "producto/producto-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable("id") Long id) {
        productoService.eliminarPorId(id);
        return "redirect:/productos";
    }
}
