package com.jesus.springboot.app.prestamos.prestamosequipocomputo.models;

public class Equipo implements Cloneable {

    private int id;
    private String nombre;
    private String categoria;
    private int numSerie;
    private boolean estado;

    public Equipo(){

    }

    public Equipo(int id, String nombre, String categoria, int numSerie, boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.numSerie = numSerie;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(int numSerie) {
        this.numSerie = numSerie;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new Equipo(id, nombre, categoria, numSerie, estado);
    }
}
