package com.jesus.springboot.app.pendientes.tareaspersonales.services;

import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Estado;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Prioridad;
import com.jesus.springboot.app.pendientes.tareaspersonales.entities.Tarea;
import com.jesus.springboot.app.pendientes.tareaspersonales.exceptions.IdTareaInvalido;
import com.jesus.springboot.app.pendientes.tareaspersonales.repositories.TareaRepository;
import io.micrometer.observation.annotation.ObservationKeyValue;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImplTareaService implements TareaService{

    @Autowired
    private TareaRepository repository;


    @Override
    public List<Tarea> findAll() {
        return (List<Tarea>) repository.findAll();
    }

    public Tarea findById(int id){
        Optional<Tarea> tarea = repository.findById(id);

        if(tarea.isPresent()){
            return tarea.get();
        }

        throw new IdTareaInvalido("Tu tarea no existe, revisa tu idTarea");

    }

    @Override
    @Transactional
    public Tarea save(Tarea tarea) {
        return repository.save(tarea);

    }

    @Override
    @Transactional
    public int updateNombreTarea(int id, String nombre) {
        return repository.updateNombreTarea(id, nombre);
    }


    @Transactional
    @Override
    public int updateEstatusTarea(int id) {
        Tarea tarea = findById(id);

        if(tarea.getEstado().equals(Estado.NO_COMPLETADO)){
            tarea.setEstado(Estado.FINALIZADO);
            repository.save(tarea);
            return 1;
        }

        tarea.setEstado(Estado.NO_COMPLETADO);
        repository.save(tarea);
        return 1;
    }

    @Override
    @Transactional
    public int updateDescripcionTarea(int id, String descipcion) {
        return repository.updateDescripcionTarea(id, descipcion);
    }

    @Override
    @Transactional
    public Tarea deleteById(int id) {
        Tarea tarea = findById(id);
        repository.delete(tarea);

        return tarea;
    }

    @Override
    @Transactional
    public int updatePriodidadTarea(int id, Prioridad prioridad) {
        return repository.updatePriodidadTarea(id, prioridad);
    }

    @Override
    @Transactional
    public List<Tarea> filterByEstado(Estado estado) {
        return repository.findByEstado(estado);
    }

    @Override
    @Transactional
    public List<Tarea> findByPrioridad(Prioridad prioridad) {
        return repository.findByPrioridad(prioridad);
    }
}
