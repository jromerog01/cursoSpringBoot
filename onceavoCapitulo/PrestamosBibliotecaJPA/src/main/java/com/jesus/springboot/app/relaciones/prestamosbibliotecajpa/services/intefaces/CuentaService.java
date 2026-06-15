package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.CrearCuentaDTO;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Cuenta;

import java.util.List;

public interface CuentaService {

    List<Cuenta> findAll();
    Cuenta crearCuenta(int idPersona, CrearCuentaDTO cuenta);
    Cuenta findById(int id);

}
