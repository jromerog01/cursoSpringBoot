package com.jesus.springboot.app.pendientes.tareaspersonales.services;

import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Estado;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Prioridad;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Tarea;

import java.time.LocalDateTime;
import java.util.List;

public interface TareaService {

    List<Tarea> findAll();
    Tarea findById(int id);
    Tarea save(Tarea tarea);
    int updateNombreTarea(int id, String nombre);
    int updateEstatusTarea(int id);
    int updateDescripcionTarea(int id, String descipcion);
    Tarea deleteById(int id);
    int updatePriodidadTarea(int id, Prioridad prioridad);
    List<Tarea> filterByEstado(Estado estado);
    List<Tarea> findByPrioridad(Prioridad prioridad);
    List<Tarea> findByNombreLike(String nombre);
    List<Tarea> findByProximas();
    List<Tarea> findByVencidas();
    List<Tarea> findAllOrderByFechaLimite();







}
