package com.jesus.springboot.app.prestamos.prestamosequipocomputo.services;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.PrestamoDTO;

import java.util.ArrayList;

public interface PrestamoService {
    public ArrayList<PrestamoDTO> findAll();
    public PrestamoDTO findById(int id);
    public Prestamo addPrestamo(Prestamo prestamo);
    public ArrayList<PrestamoDTO> findPrestamosActivos();
    public ArrayList<PrestamoDTO> devolverPrestamo(int idUsuario, int idEquipo);
    public void mapPrestamos();
    public ArrayList<PrestamoDTO> findByIdUsuario(int idUsuario);
    public ArrayList<Prestamo> getPrestamos();


    }
