package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Equipo;

import java.util.ArrayList;

public interface EquipoRepository {

    public ArrayList<Equipo> findAll();
    public Equipo findById(int id);
    public Equipo createEquipo(Equipo equipo);
    public ArrayList<Equipo> filterByEstado(boolean estado);
    public ArrayList<Equipo> filterByCategoria(String categoria);
//    public Equipo updateNombre(int id, String nuevoNombre);



}
