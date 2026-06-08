package com.jesus.springboot.app.cafeteria.repaso_deportes.models;

public class PersonaDTO {

    private String nombreCompleto;
    private String facultad;
    private String deporte;
    private String dependencia;

    public PersonaDTO(String nombreCompleto, String facultad, String deporte, String dependencia) {
        this.nombreCompleto = nombreCompleto;
        this.facultad = facultad;
        this.deporte = deporte;
        this.dependencia = dependencia;
    }

    public PersonaDTO() {
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public String getDependencia() {
        return dependencia;
    }

    public void setDependencia(String dependencia) {
        this.dependencia = dependencia;
    }
}
