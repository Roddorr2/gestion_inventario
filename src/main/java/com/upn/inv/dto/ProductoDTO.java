package com.upn.inv.dto;

public class ProductoDTO {

    private Long idProducto;
    private String codigo;
    private String nombre;
    private Double precioUnitario;
    private Integer stockActual;
    private Integer stockMinimo;
    private String descripcion;
    private CategoriaDTO categoria;
    private UbicacionAlmacenDTO ubicacion;

    public ProductoDTO() {
    }

    public ProductoDTO(Long idProducto, String codigo, String nombre, Double precioUnitario, Integer stockActual, Integer stockMinimo, String descripcion, CategoriaDTO categoria, UbicacionAlmacenDTO ubicacion) {
        this.idProducto = idProducto;
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
    }

    public UbicacionAlmacenDTO getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(UbicacionAlmacenDTO ubicacion) {
        this.ubicacion = ubicacion;
    }
}
