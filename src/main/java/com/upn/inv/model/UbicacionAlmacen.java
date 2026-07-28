package com.upn.inv.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "ubicaciones_almacen")
public class UbicacionAlmacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ubicacion")
    private Long idUbicacion;

    @NotBlank(message = "La zona es obligatoria")
    @Size(max = 50)
    @Column(name = "zona", nullable = false, length = 50)
    private String zona;

    @NotBlank(message = "El estante es obligatorio")
    @Size(max = 50)
    @Column(name = "estante", nullable = false, length = 50)
    private String estante;

    @NotBlank(message = "El nivel es obligatorio")
    @Size(max = 50)
    @Column(name = "nivel", nullable = false, length = 50)
    private String nivel;

    @OneToMany(mappedBy = "ubicacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Producto> productos;

    public UbicacionAlmacen() {
    }

    public UbicacionAlmacen(Long idUbicacion, String zona, String estante, String nivel) {
        this.idUbicacion = idUbicacion;
        this.zona = zona;
        this.estante = estante;
        this.nivel = nivel;
    }

    public String getDetalleCompleto() {
        return zona + " - " + estante + " - " + nivel;
    }

    public Long getIdUbicacion() {
        return idUbicacion;
    }

    public void setIdUbicacion(Long idUbicacion) {
        this.idUbicacion = idUbicacion;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getEstante() {
        return estante;
    }

    public void setEstante(String estante) {
        this.estante = estante;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}
