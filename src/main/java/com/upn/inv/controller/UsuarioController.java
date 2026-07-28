package com.upn.inv.controller;

import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.model.Usuario;
import com.upn.inv.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    private boolean esAdministradorInvalido(HttpSession session) {
        UsuarioDTO user = (UsuarioDTO) session.getAttribute("usuarioLogueado");
        return user == null || !"ADMIN".equals(user.getRol());
    }

    @GetMapping
    public String listarUsuarios(HttpSession session, Model model) {
        if (esAdministradorInvalido(session)) {
            return "redirect:/index";
        }
        model.addAttribute("usuarios", usuarioService.buscarTodos());
        return "usuario/usuario-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(HttpSession session, Model model) {
        if (esAdministradorInvalido(session)) {
            return "redirect:/index";
        }
        model.addAttribute("usuario", new Usuario());
        return "usuario/usuario-form";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(
            @Valid @ModelAttribute("usuario") Usuario usuario,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {
        
        if (esAdministradorInvalido(session)) {
            return "redirect:/index";
        }

        if (bindingResult.hasErrors()) {
            return "usuario/usuario-form";
        }

        try {
            if (usuario.getIdUsuario() != null && usuario.getIdUsuario() == 0) {
                usuario.setIdUsuario(null);
            }
            usuarioService.guardar(usuario);
            return "redirect:/usuarios";
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar el usuario: " + e.getMessage());
            return "usuario/usuario-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, HttpSession session, Model model) {
        if (esAdministradorInvalido(session)) {
            return "redirect:/index";
        }
        Usuario usuario = usuarioService.buscarEntidadPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
        model.addAttribute("usuario", usuario);
        return "usuario/usuario-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable("id") Long id, HttpSession session) {
        if (esAdministradorInvalido(session)) {
            return "redirect:/index";
        }
        usuarioService.eliminarPorId(id);
        return "redirect:/usuarios";
    }
}
