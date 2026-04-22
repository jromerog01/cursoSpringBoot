package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;

import java.util.ArrayList;

public interface PrestamoService {
    public ArrayList<Prestamo> findAll();
    public Prestamo findById(int id);


}
