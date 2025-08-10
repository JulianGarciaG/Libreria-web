package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models;

public class Autores {
    private int idAutor;
    private String nombres;
    private String apelldos;

    private String estado = "ACTIVO";

    public Autores(String nombres, String apelldos, String estado) {
        this.nombres = nombres;
        this.apelldos = apelldos;
        this.estado = estado;
    }

    public Autores() {

    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApelldos() {
        return apelldos;
    }

    public void setApelldos(String apelldos) {
        this.apelldos = apelldos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
