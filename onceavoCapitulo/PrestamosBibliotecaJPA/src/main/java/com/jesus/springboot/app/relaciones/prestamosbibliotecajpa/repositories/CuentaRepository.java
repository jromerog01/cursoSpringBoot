package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Cuenta;
import org.springframework.data.repository.CrudRepository;

public interface CuentaRepository extends CrudRepository<Cuenta, Integer> {
    Integer id(int id);
}
