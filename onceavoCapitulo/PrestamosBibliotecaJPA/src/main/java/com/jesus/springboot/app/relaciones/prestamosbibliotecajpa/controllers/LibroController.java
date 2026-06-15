package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.controllers;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Libro;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService service;


    @GetMapping
    public List<Libro> findAll(){
        return service.findAll();
    }

    @GetMapping("/{idLibro}")
    public Libro findById(@PathVariable int idLibro){
        return service.findById(idLibro);
    }

    @PostMapping
    public Libro save(@RequestBody Libro libro){
        return service.save(libro);
    }

}
