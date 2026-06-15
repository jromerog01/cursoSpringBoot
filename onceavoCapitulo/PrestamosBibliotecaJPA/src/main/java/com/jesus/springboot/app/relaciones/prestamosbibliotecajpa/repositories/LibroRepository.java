package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Libro;
import org.springframework.data.repository.CrudRepository;

public interface LibroRepository extends CrudRepository<Libro, Integer> {
}
