package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;
import org.springframework.data.repository.CrudRepository;

public interface PersonaRepository extends CrudRepository<Persona, Integer> {
}
