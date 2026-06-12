package com.jesus.springboot.app.jpa.mascotasjpa.entities;

public class MascotaDTO {

    private String nombreEdad;
    private String raza;


    public MascotaDTO(String nombreEdad, String raza) {
        this.nombreEdad = nombreEdad;
        this.raza = raza;
    }

    public MascotaDTO() {
    }

    public String getNombreEdad() {
        return nombreEdad;
    }

    public void setNombreEdad(String nombreEdad) {
        this.nombreEdad = nombreEdad;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public String toString() {
        return nombreEdad + " y es un " + raza + ", \n";
    }
}
