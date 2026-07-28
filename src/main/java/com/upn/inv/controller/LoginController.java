package com.upn.inv.controller;

import com.upn.inv.dto.LoginDTO;
import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private ProductoService productoService;
    @Autowired
    private CategoriaService categoriaService;
    @Autowired
    private ProveedorService proveedorService;
    @Autowired
    private MovimientoInventarioService movimientoService;

    @GetMapping("/login")
    public String mostrarFormularioLogin(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogueado") != null) {
            return "redirect:/index";
        }
        model.addAttribute("loginRequest", new LoginDTO());
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(
            @Valid @ModelAttribute("loginRequest") LoginDTO loginRequest,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "login";
        }

        try {
            // Utilizar el método en español
            UsuarioDTO usuario = usuarioService.iniciarSesion(loginRequest.getUsername(), loginRequest.getPassword());
            session.setAttribute("usuarioLogueado", usuario);
            return "redirect:/index";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }

    @GetMapping({"/", "/index"})
    public String mostrarDashboard(HttpSession session, Model model) {
        UsuarioDTO usuario = (UsuarioDTO) session.getAttribute("usuarioLogueado");
        model.addAttribute("usuario", usuario);
        
        model.addAttribute("totalProductos", productoService.buscarTodos().size());
        model.addAttribute("totalCategorias", categoriaService.buscarTodos().size());
        model.addAttribute("totalProveedores", proveedorService.buscarTodos().size());
        model.addAttribute("totalMovimientos", movimientoService.buscarTodos().size());
        
        return "index";
    }
}
