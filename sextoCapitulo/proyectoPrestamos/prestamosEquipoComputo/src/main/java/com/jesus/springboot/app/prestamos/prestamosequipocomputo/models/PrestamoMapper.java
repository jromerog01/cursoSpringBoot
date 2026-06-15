package com.jesus.springboot.app.prestamos.prestamosequipocomputo.models;

import java.util.Date;

public class PrestamoMapper {

    private int id;
    private Usuario usuario;
    private Equipo equipo;
    private Date date;

    public PrestamoMapper(int id, Usuario usuario, Equipo equipo, Date date) {
        this.id = id;
        this.usuario = usuario;
        this.equipo = equipo;
        this.date = date;
    }

    public PrestamoMapper() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
