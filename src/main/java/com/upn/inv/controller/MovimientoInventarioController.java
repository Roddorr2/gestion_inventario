package com.upn.inv.controller;

import com.upn.inv.dto.UsuarioDTO;
import com.upn.inv.model.MovimientoInventario;
import com.upn.inv.model.Producto;
import com.upn.inv.model.TipoMovimiento;
import com.upn.inv.model.Usuario;
import com.upn.inv.repository.ProductoRepository;
import com.upn.inv.service.MovimientoInventarioService;
import com.upn.inv.service.ProductoService;
import com.upn.inv.service.ProveedorService;
import com.upn.inv.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/movimientos")
public class MovimientoInventarioController {

    @Autowired
    private MovimientoInventarioService movimientoService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public String listarMovimientos(Model model) {
        model.addAttribute("movimientos", movimientoService.buscarTodos());
        return "movimiento/movimiento-lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("movimiento", new MovimientoInventario());
        model.addAttribute("productos", productoService.buscarTodos());
        model.addAttribute("proveedores", proveedorService.buscarTodos());
        model.addAttribute("tipos", TipoMovimiento.values());
        return "movimiento/movimiento-form";
    }

    @PostMapping("/guardar")
    public String guardarMovimiento(
            @Valid @ModelAttribute("movimiento") MovimientoInventario movimiento,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("productos", productoService.buscarTodos());
            model.addAttribute("proveedores", proveedorService.buscarTodos());
            model.addAttribute("tipos", TipoMovimiento.values());
            return "movimiento/movimiento-form";
        }

        try {
            Producto producto = productoRepository.findById(movimiento.getProducto().getIdProducto())
                    .orElseThrow(() -> new IllegalArgumentException("El producto especificado no existe"));

            if (movimiento.getTipoMovimiento() == TipoMovimiento.ENTRADA) {
                producto.setStockActual(producto.getStockActual() + movimiento.getCantidad());
            } else if (movimiento.getTipoMovimiento() == TipoMovimiento.SALIDA) {
                if (producto.getStockActual() < movimiento.getCantidad()) {
                    throw new IllegalArgumentException("Stock insuficiente para realizar la salida. Stock actual: " + producto.getStockActual());
                }
                producto.setStockActual(producto.getStockActual() - movimiento.getCantidad());
            } else if (movimiento.getTipoMovimiento() == TipoMovimiento.AJUSTE) {
                producto.setStockActual(movimiento.getCantidad());
            }

            // Guardar producto modificado en base de datos desde el controlador
            productoRepository.save(producto);

            // Cargar y enlazar dependencias en el controlador
            movimiento.setProducto(producto);
            
            if (movimiento.getProveedor() != null && movimiento.getProveedor().getIdProveedor() != null) {
                movimiento.setProveedor(proveedorService.buscarEntidadPorId(movimiento.getProveedor().getIdProveedor()).orElse(null));
            } else {
                movimiento.setProveedor(null);
            }

            UsuarioDTO loggedUser = (UsuarioDTO) session.getAttribute("usuarioLogueado");
            Usuario usuario = usuarioService.buscarEntidadPorId(loggedUser.getIdUsuario())
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no válido"));
            movimiento.setUsuario(usuario);

            // Guardar movimiento
            movimientoService.guardar(movimiento);
            return "redirect:/movimientos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar movimiento: " + e.getMessage());
            model.addAttribute("productos", productoService.buscarTodos());
            model.addAttribute("proveedores", proveedorService.buscarTodos());
            model.addAttribute("tipos", TipoMovimiento.values());
            return "movimiento/movimiento-form";
        }
    }
}
