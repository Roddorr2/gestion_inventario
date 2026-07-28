package com.upn.inv.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "conteos_fisicos")
public class ConteoFisico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_conteo")
    private Long idConteo;

    @NotNull(message = "La cantidad contada es obligatoria")
    @Min(value = 0, message = "La cantidad contada debe ser mayor o igual a 0")
    @Column(name = "cantidad_contada", nullable = false)
    private Integer cantidadContada;

    @NotNull(message = "La cantidad del sistema es obligatoria")
    @Min(value = 0, message = "La cantidad del sistema debe ser mayor o igual a 0")
    @Column(name = "cantidad_sistema", nullable = false)
    private Integer cantidadSistema;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    public ConteoFisico() {
    }

    public ConteoFisico(Long idConteo, Integer cantidadContada, Integer cantidadSistema, LocalDateTime fecha, Producto producto, Usuario usuario) {
        this.idConteo = idConteo;
        this.cantidadContada = cantidadContada;
        this.cantidadSistema = cantidadSistema;
        this.fecha = fecha;
        this.producto = producto;
        this.usuario = usuario;
    }

    public Integer getDiferencia() {
        return cantidadContada - cantidadSistema;
    }

    public Long getIdConteo() {
        return idConteo;
    }

    public void setIdConteo(Long idConteo) {
        this.idConteo = idConteo;
    }

    public Integer getCantidadContada() {
        return cantidadContada;
    }

    public void setCantidadContada(Integer cantidadContada) {
        this.cantidadContada = cantidadContada;
    }

    public Integer getCantidadSistema() {
        return cantidadSistema;
    }

    public void setCantidadSistema(Integer cantidadSistema) {
        this.cantidadSistema = cantidadSistema;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
