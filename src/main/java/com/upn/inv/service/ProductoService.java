package com.upn.inv.service;

import com.upn.inv.dto.CategoriaDTO;
import com.upn.inv.dto.ProductoDTO;
import com.upn.inv.dto.UbicacionAlmacenDTO;
import com.upn.inv.model.Producto;
import com.upn.inv.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public ProductoDTO convertirDTO(Producto producto) {
        if (producto == null) return null;
        
        CategoriaDTO catDto = null;
        if (producto.getCategoria() != null) {
            catDto = new CategoriaDTO(
                    producto.getCategoria().getIdCategoria(),
                    producto.getCategoria().getNombre()
            );
        }

        UbicacionAlmacenDTO ubDto = null;
        if (producto.getUbicacion() != null) {
            ubDto = new UbicacionAlmacenDTO(
                    producto.getUbicacion().getIdUbicacion(),
                    producto.getUbicacion().getZona(),
                    producto.getUbicacion().getEstante(),
                    producto.getUbicacion().getNivel()
            );
        }

        return new ProductoDTO(
                producto.getIdProducto(),
                producto.getCodigo(),
                producto.getNombre(),
                producto.getPrecioUnitario(),
                producto.getStockActual(),
                producto.getStockMinimo(),
                producto.getDescripcion(),
                catDto,
                ubDto
        );
    }

    @Transactional(readOnly = true)
    public List<ProductoDTO> buscarTodos() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoDTO> dtos = new ArrayList<>();
        for (Producto p : productos) {
            dtos.add(convertirDTO(p));
        }
        return dtos;
    }

    public List<Producto> buscarTodosEntidades() {
        return productoRepository.findAll();
    }

    public Optional<ProductoDTO> buscarPorId(Long id) {
        return productoRepository.findById(id).map(this::convertirDTO);
    }

    public Optional<Producto> buscarEntidadPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Optional<ProductoDTO> buscarPorCodigo(String codigo) {
        return productoRepository.buscarPorCodigo(codigo).map(this::convertirDTO);
    }

    public ProductoDTO guardar(Producto producto) {
        Producto guardado = productoRepository.save(producto);
        return convertirDTO(guardado);
    }

    @Transactional
    public void eliminarPorId(Long id) {
        productoRepository.deleteById(id);
    }
}
