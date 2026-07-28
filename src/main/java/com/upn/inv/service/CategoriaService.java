package com.upn.inv.service;

import com.upn.inv.dto.CategoriaDTO;
import com.upn.inv.model.Categoria;
import com.upn.inv.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public CategoriaDTO convertirDTO(Categoria categoria) {
        if (categoria == null) return null;
        return new CategoriaDTO(
                categoria.getIdCategoria(),
                categoria.getNombre()
        );
    }

    public List<CategoriaDTO> buscarTodos() {
        List<Categoria> categorias = categoriaRepository.findAll();
        List<CategoriaDTO> dtos = new ArrayList<>();
        for (Categoria c : categorias) {
            dtos.add(convertirDTO(c));
        }
        return dtos;
    }

    public Optional<CategoriaDTO> buscarPorId(Long id) {
        return categoriaRepository.findById(id).map(this::convertirDTO);
    }

    public Optional<Categoria> buscarEntidadPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    public CategoriaDTO guardar(Categoria categoria) {
        Categoria guardada = categoriaRepository.save(categoria);
        return convertirDTO(guardada);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        categoriaRepository.deleteById(id);
    }
}
