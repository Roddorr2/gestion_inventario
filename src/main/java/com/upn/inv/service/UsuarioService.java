package com.upn.inv.service;

import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.model.Usuario;
import com.upn.inv.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Método de conversión DTO manual
    public UsuarioDTO convertirDTO(Usuario usuario) {
        if (usuario == null) return null;
        return new UsuarioDTO(
                usuario.getIdUsuario(),
                usuario.getNombreCompleto(),
                usuario.getUsername(),
                usuario.getRol(),
                usuario.getActivo()
        );
    }

    public UsuarioDTO iniciarSesion(String username, String password) {
        Optional<Usuario> optUsuario = usuarioRepository.buscarPorUsernameYPassword(username, password);
        
        if (optUsuario.isEmpty()) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        }

        Usuario usuario = optUsuario.get();

        if (Boolean.FALSE.equals(usuario.getActivo())) {
            throw new IllegalArgumentException("Esta cuenta de usuario está inactiva");
        }

        return convertirDTO(usuario);
    }

    public List<UsuarioDTO> buscarTodos() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioDTO> dtos = new ArrayList<>();
        for (Usuario u : usuarios) {
            dtos.add(convertirDTO(u));
        }
        return dtos;
    }

    public Optional<UsuarioDTO> buscarPorId(Long id) {
        return usuarioRepository.findById(id).map(this::convertirDTO);
    }

    public Optional<Usuario> buscarEntidadPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public UsuarioDTO guardar(Usuario usuario) {
        Usuario guardado = usuarioRepository.save(usuario);
        return convertirDTO(guardado);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        usuarioRepository.deleteById(id);
    }
}
