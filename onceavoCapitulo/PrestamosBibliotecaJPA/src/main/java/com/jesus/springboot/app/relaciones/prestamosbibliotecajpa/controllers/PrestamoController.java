package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.controllers;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Prestamo;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.PrestamoDTO;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService service;

    @GetMapping
    public List<PrestamoDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/{idPrestamo}")
    public Prestamo findById(@PathVariable int idPrestamo){
        return service.findById(idPrestamo);
    }

    @PostMapping("/{idCuenta}/{idLibro}")
    public PrestamoDTO crearPrestamo(@PathVariable int idCuenta, @PathVariable int idLibro){
        return service.crearPrestamo(idCuenta, idLibro);
    }



}
