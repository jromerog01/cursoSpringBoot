package com.jesus.springboot.app.prestamos.prestamosequipocomputo.models;

public class Usuario implements Cloneable {

    private int id;
    private String nombre;
    private String email;

    public Usuario(){

    }

    public Usuario(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new Usuario(id, nombre, email);
    }
}
