package com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.controllers;

import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.CrearCuentaDTO;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Cuenta;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.entities.Persona;
import com.jesus.springboot.app.relaciones.prestamosbibliotecajpa.services.intefaces.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaController {

    @Autowired
    private CuentaService service;

    @GetMapping
    public List<Cuenta> findAll(){
        return service.findAll();
    }

    @PostMapping("/{idPersona}")
    public Cuenta crearCuenta(@PathVariable int idPersona, @RequestBody CrearCuentaDTO cuenta){
        return service.crearCuenta(idPersona, cuenta);
    }

    @GetMapping("/{idCuenta}")
    public Cuenta findById(@PathVariable int idCuenta){
        return service.findById(idCuenta);
    }

}
