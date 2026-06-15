package com.jesus.springboot.app.prestamos.prestamosequipocomputo.models;

import java.util.Date;

public class PrestamoDTO {

    private int id;
    private String usuario;
    private String equipo;
    private Date date;

    public PrestamoDTO(int id, String usuario, String equipo, Date date) {
        this.id = id;
        this.usuario = usuario;
        this.equipo = equipo;
        this.date = date;
    }

    public PrestamoDTO(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
