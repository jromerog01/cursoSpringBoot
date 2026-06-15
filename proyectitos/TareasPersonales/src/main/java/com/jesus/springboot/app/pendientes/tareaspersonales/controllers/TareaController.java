package com.jesus.springboot.app.pendientes.tareaspersonales.controllers;

import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Estado;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Prioridad;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Tarea;
import com.jesus.springboot.app.pendientes.tareaspersonales.services.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    @GetMapping
    public List<Tarea> findAll(){
        return service.findAll();
    }

    @PostMapping
    public Tarea save(@RequestBody Tarea tarea){
        return service.save(tarea);
    }

    @GetMapping("/{idTarea}")
    public Tarea findById(@PathVariable int idTarea){
        return service.findById(idTarea);
    }

    @PutMapping("/{idTarea}")
    public int updateNombreTarea(@PathVariable int idTarea, @RequestBody String nombre){
        return service.updateNombreTarea(idTarea, nombre);
    }

    @PutMapping("/estatus/{idTarea}")
    public int updateEstatusTarea(@PathVariable int idTarea){
        return service.updateEstatusTarea(idTarea);
    }

    @PutMapping("/descripcion/{idTarea}")
    public int updateDescripcionTarea(@PathVariable int idTarea, @RequestBody String descripcion){
        return service.updateDescripcionTarea(idTarea, descripcion);
    }

    @DeleteMapping("/{idTarea}")
    public Tarea deleteById(@PathVariable int idTarea){
        return service.deleteById(idTarea);
    }

    @PutMapping("/prioridad/{idTarea}")
    public int updatePriodidadTarea(@PathVariable int idTarea, @RequestBody Prioridad prioridad){
        return service.updatePriodidadTarea(idTarea, prioridad);
    }

    @GetMapping("/estado/{estado}")
    public List<Tarea> findByEstado(@PathVariable Estado estado){
        return service.filterByEstado(estado);
    }

    @GetMapping("/prioridad/{prioridad}")
    public List<Tarea> findByPrioridad(@PathVariable Prioridad prioridad){
        return service.findByPrioridad(prioridad);
    }

    @GetMapping("/findByNombre/{findByNombre}")
    public List<Tarea> findByNombreLike(@PathVariable String findByNombre){
        return service.findByNombreLike(findByNombre);
    }

    @GetMapping("/proximas")
    public List<Tarea> findByProximas(){
        return service.findByProximas();
    }

    @GetMapping("/vencidas")
    public List<Tarea> findByVencidas(){
        return service.findByVencidas();
    }

    @GetMapping("/descOrder")
    public List<Tarea> descOrder(){
        return service.findAllOrderByFechaLimite();
    }



}
