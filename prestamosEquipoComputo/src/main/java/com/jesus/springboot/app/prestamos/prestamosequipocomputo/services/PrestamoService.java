package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.PrestamoDTO;

import java.util.ArrayList;

public interface PrestamoService {
    public ArrayList<PrestamoDTO> findAll();
    public Prestamo findById(int id);
    public Prestamo addPrestamo(Prestamo prestamo);


}
