package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.implementations;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Libro;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.exceptions.IdLibroInvalido;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.repositories.LibroRepository;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImplLibroService implements LibroService {

    @Autowired
    private LibroRepository repository;

    @Override
    public List<Libro> findAll() {
        return (List<Libro>) repository.findAll();
    }

    @Override
    public Libro findById(int id) {
        Optional<Libro> libro = repository.findById(id);

        if(libro.isPresent()){
            return libro.get();
        }
        throw new IdLibroInvalido("Tu libro no existe");
    }

    @Override
    public Libro save(Libro libro) {
        return repository.save(libro);
    }
}
