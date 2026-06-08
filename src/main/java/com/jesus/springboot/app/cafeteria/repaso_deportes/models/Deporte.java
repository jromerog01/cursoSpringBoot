package com.jesus.springboot.app.cafeteria.repaso_deportes.models;

public class Deporte {

    private int idDeporte;
    private String nombre;
    private String institucion;

    public Deporte(int idDeporte, String nombre, String institucion) {
        this.idDeporte = idDeporte;
        this.nombre = nombre;
        this.institucion = institucion;
    }

    public Deporte() {
    }

    public int getIdDeporte() {
        return idDeporte;
    }

    public void setIdDeporte(int idDeporte) {
        this.idDeporte = idDeporte;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
}
