package com.upn.inv.controller;

import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.model.ConteoFisico;
import com.upn.inv.model.Producto;
import com.upn.inv.model.Usuario;
import com.upn.inv.repository.ProductoRepository;
import com.upn.inv.service.ConteoFisicoService;
import com.upn.inv.service.ProductoService;
import com.upn.inv.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/conteos")
public class ConteoFisicoController {

    @Autowired
    private ConteoFisicoService conteoService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public String listarConteos(Model model) {
        model.addAttribute("conteos", conteoService.buscarTodos());
        return "conteo/conteo-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("conteo", new ConteoFisico());
        model.addAttribute("productos", productoService.buscarTodos());
        return "conteo/conteo-form";
    }

    @PostMapping("/guardar")
    public String guardarConteo(
            @Valid @ModelAttribute("conteo") ConteoFisico conteo,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("productos", productoService.buscarTodos());
            return "conteo/conteo-form";
        }

        try {
            
            Producto producto = productoRepository.findById(conteo.getProducto().getIdProducto())
                    .orElseThrow(() -> new IllegalArgumentException("El producto especificado no existe"));

            // Ajustar stock físico actual del producto
            producto.setStockActual(conteo.getCantidadContada());
            productoRepository.save(producto);

            // Enlazar dependencias
            conteo.setProducto(producto);

            UsuarioDTO loggedUser = (UsuarioDTO) session.getAttribute("usuarioLogueado");
            Usuario usuario = usuarioService.buscarEntidadPorId(loggedUser.getIdUsuario())
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no válido"));
            conteo.setUsuario(usuario);

            // Guardar auditoría con cantidadSistema recibida del cliente
            conteoService.guardar(conteo);
            return "redirect:/conteos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar conteo: " + e.getMessage());
            model.addAttribute("productos", productoService.buscarTodos());
            return "conteo/conteo-form";
        }
    }
}
