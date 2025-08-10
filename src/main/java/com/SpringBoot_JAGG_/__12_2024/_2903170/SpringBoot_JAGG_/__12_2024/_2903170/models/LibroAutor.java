package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models;

public class LibroAutor {
    private int idAutor;
    private int isbn;
    private String estado = "ACTIVO";

    public LibroAutor(int idAutor,int isbn, String estado) {
        this.idAutor = idAutor;
        this.isbn = isbn;
        this.estado = estado;
    }

    public LibroAutor() {

    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
