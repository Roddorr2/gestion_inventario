package com.upn.inv.dto;

public class ReporteDTO {

    private Long idReporte;
    private String tipo;
    private String fechaGeneracion;
    private Long idUsuario;
    private String usuarioNombreCompleto;

    public ReporteDTO() {
    }

    public ReporteDTO(Long idReporte, String tipo, String fechaGeneracion, Long idUsuario, String usuarioNombreCompleto) {
        this.idReporte = idReporte;
        this.tipo = tipo;
        this.fechaGeneracion = fechaGeneracion;
        this.idUsuario = idUsuario;
        this.usuarioNombreCompleto = usuarioNombreCompleto;
    }

    public Long getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(Long idReporte) {
        this.idReporte = idReporte;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuarioNombreCompleto() {
        return usuarioNombreCompleto;
    }

    public void setUsuarioNombreCompleto(String usuarioNombreCompleto) {
        this.usuarioNombreCompleto = usuarioNombreCompleto;
    }
}
