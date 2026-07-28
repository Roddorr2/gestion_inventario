package com.upn.inv.dto;

public class UbicacionAlmacenDTO {

    private Long idUbicacion;
    private String zona;
    private String estante;
    private String nivel;

    public UbicacionAlmacenDTO() {
    }

    public UbicacionAlmacenDTO(Long idUbicacion, String zona, String estante, String nivel) {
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
}
