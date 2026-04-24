package com.jesus.springboot.app.prestamos.prestamosequipocomputo.controllers;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.Prestamo;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.models.PrestamoDTO;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.ImplPrestamoService;
import com.jesus.springboot.app.prestamos.prestamosequipocomputo.services.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private ImplPrestamoService service;

    @GetMapping("/findAll")
    public ArrayList<PrestamoDTO> findAll(){
        service.mapPrestamos();
        return service.findAll();
    }

    @GetMapping("/findById/{id}")
    public PrestamoDTO findById(@PathVariable int id){
        return service.findById(id);
    }


    @GetMapping("/activos")
    public ArrayList<PrestamoDTO> findPrestamosActivos(){
        service.mapPrestamos();
        return service.findPrestamosActivos();
    }

    @GetMapping("/findByUsuario/{id}")
    public ArrayList<PrestamoDTO> findByUsuario(@PathVariable int id){
        return service.findByIdUsuario(id);
    }

    @GetMapping("/raw")
    public ArrayList<Prestamo> getRaw(){
        return service.getPrestamos();
    }

    @PutMapping("/devolver/{idUsuario}/{idEquipo}")
    public ArrayList<PrestamoDTO> devolverPrestamo(@PathVariable int idUsuario, @PathVariable int idEquipo){
        return service.devolverPrestamo(idUsuario, idEquipo);
    }


    @PostMapping("/post")
    public Prestamo addPrestamo(@RequestBody Prestamo prestamo){
        return service.addPrestamo(prestamo);
    }




}
