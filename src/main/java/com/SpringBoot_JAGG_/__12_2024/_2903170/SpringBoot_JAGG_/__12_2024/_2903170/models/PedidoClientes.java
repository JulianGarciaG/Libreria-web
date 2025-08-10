package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models;

import java.util.Date;

public class PedidoClientes {
    private int idPedido;
    private int nroPedido;
    private int idCliente;
    private int isbn;
    private Date fechaPedido;
    private int cantidad;
    private int subTotal;
    private String estado = "ACTIVO";

    public PedidoClientes(int nroPedido, int idCliente, int isbn, Date fechaPedido, int cantidad, int subTotal, String estado) {
        this.nroPedido = nroPedido;
        this.idCliente = idCliente;
        this.isbn = isbn;
        this.fechaPedido = fechaPedido;
        this.cantidad = cantidad;
        this.subTotal = subTotal;
        this.estado = estado;
    }

    public PedidoClientes() {

    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getNroPedido() {
        return nroPedido;
    }

    public void setNroPedido(int nroPedido) {
        this.nroPedido = nroPedido;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public Date getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(Date fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(int subTotal) {
        this.subTotal = subTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
