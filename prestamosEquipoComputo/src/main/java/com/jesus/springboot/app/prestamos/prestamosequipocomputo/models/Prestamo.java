package com.jesus.springboot.app.prestamos.prestamosequipocomputo.models;

import java.util.Date;

public class Prestamo implements Cloneable{

    private int id;
    private int idUsuario;
    private int idEquipo;
    private Date date;

    public Prestamo(){

    }

    public Prestamo(int id, int idUsuario, int idEquipo, Date date) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idEquipo = idEquipo;
        this.date = date;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new Prestamo(id, idUsuario, idEquipo, date);
    }
}
