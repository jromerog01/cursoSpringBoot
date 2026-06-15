package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Libro;

import java.util.List;

public interface LibroService {

    List<Libro> findAll();
    Libro findById(int id);
    Libro save(Libro libro);

}
