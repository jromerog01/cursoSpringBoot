package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Prestamo;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.PrestamoDTO;

import java.util.List;

public interface PrestamoService {
    List<PrestamoDTO> findAll();
    Prestamo findById(int id);
    PrestamoDTO crearPrestamo(int idCuenta, int idLibro);


}
