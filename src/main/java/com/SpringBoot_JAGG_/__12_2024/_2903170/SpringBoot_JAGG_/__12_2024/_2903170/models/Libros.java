package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models;

import java.sql.Date;

public class Libros {
    private int isbn;
    private String titulo;
    private Date fechaPublicacion;
    private int idCategoria;
    private int precio;
    private String portada;
    private int cantidadStock;
    private String estado = "ACTIVO";

    public Libros(String titulo, Date fechaPublicacion, int idCategoria, int precio, String portada, int cantidadStock, String estado) {
        this.titulo = titulo;
        this.fechaPublicacion = fechaPublicacion;
        this.idCategoria = idCategoria;
        this.precio = precio;
        this.portada = portada;
        this.cantidadStock = cantidadStock;
        this.estado = estado;
    }

    public Libros() {

    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Date getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getPortada() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
