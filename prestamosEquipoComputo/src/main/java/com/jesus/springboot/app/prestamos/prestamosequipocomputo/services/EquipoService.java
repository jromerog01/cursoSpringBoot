package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;

import java.util.ArrayList;

public interface EquipoService {

    public ArrayList<Equipo> findAll();
    public Equipo findById(int id);
    public Equipo createEquipo(Equipo equipo);
    public ArrayList<Equipo> filterByEstado(boolean estado);
    public ArrayList<Equipo> filterByCategoria(String categoria);
    public Equipo updateNombre(int id, String nuevoNombre);




}
