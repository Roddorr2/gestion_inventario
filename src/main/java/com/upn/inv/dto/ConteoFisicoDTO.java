package com.upn.inv.dto;

public class ConteoFisicoDTO {

    private Long idConteo;
    private Integer cantidadContada;
    private Integer cantidadSistema;
    private String fecha;
    private Long idProducto;
    private String productoNombre;
    private String productoCodigo;
    private Long idUsuario;
    private String usuarioNombreCompleto;

    public ConteoFisicoDTO() {
    }

    public ConteoFisicoDTO(Long idConteo, Integer cantidadContada, Integer cantidadSistema, String fecha, Long idProducto, String productoNombre, String productoCodigo, Long idUsuario, String usuarioNombreCompleto) {
        this.idConteo = idConteo;
        this.cantidadContada = cantidadContada;
        this.cantidadSistema = cantidadSistema;
        this.fecha = fecha;
        this.idProducto = idProducto;
        this.productoNombre = productoNombre;
        this.productoCodigo = productoCodigo;
        this.idUsuario = idUsuario;
        this.usuarioNombreCompleto = usuarioNombreCompleto;
    }

    public Integer getDiferencia() {
        if (cantidadContada == null || cantidadSistema == null) return 0;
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

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public void setProductoNombre(String productoNombre) {
        this.productoNombre = productoNombre;
    }

    public String getProductoCodigo() {
        return productoCodigo;
    }

    public void setProductoCodigo(String productoCodigo) {
        this.productoCodigo = productoCodigo;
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
