package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Prestamo;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.PrestamoDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PrestamoRepository extends CrudRepository<Prestamo, Integer> {

    @Query("select p from Prestamo p")
    List<Prestamo> findAllFormat();

}
