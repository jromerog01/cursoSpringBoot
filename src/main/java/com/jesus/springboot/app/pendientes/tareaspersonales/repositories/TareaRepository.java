package com.jesus.springboot.app.pendientes.tareaspersonales.repositories;

import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Estado;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Prioridad;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Tarea;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TareaRepository extends CrudRepository<Tarea, Integer> {

    @Query("update Tarea t set t.nombre = ?2 where t.idTarea = ?1")
    @Modifying
    int updateNombreTarea(int id, String nombre);

    @Query("update Tarea t set t.descripcion = ?2 where t.idTarea = ?1")
    @Modifying
    int updateDescripcionTarea(int id, String descipcion);

    @Query("update Tarea t set t.prioridad = ?2 where t.idTarea = ?1")
    @Modifying
    int updatePriodidadTarea(int id, Prioridad prioridad);

    List<Tarea> findByEstado(Estado estado);

    List<Tarea> findByPrioridad(Prioridad prioridad);

    List<Tarea> findByNombreContaining(String nombre);

    @Query("select t from Tarea t where t.fechaLimite >= :inicio and t.fechaLimite <= :fin and t.estado = NO_COMPLETADO")
    List<Tarea> findByProximas(LocalDateTime inicio, LocalDateTime fin);

    @Query("select t from Tarea t where t.fechaLimite < :corte and t.estado = NO_COMPLETADO")
    List<Tarea> findByVencidas(LocalDateTime corte);

    @Query("select t from Tarea t where t.fechaLimite > current timestamp and t.estado = NO_COMPLETADO order by t.fechaLimite asc")
    List<Tarea> findAllOrderByFechaLimite();



}
