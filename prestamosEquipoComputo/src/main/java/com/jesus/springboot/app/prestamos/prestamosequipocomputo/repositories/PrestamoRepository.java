package com.jesus.springboot.app.prestamos.prestamosequipocomputo.repositories;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;

import java.util.ArrayList;

public interface PrestamoRepository {
    public ArrayList<Prestamo> findAll();
    public Prestamo findById(int id);
    public Prestamo addPrestamo(Prestamo prestamo);

}
