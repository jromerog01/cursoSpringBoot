package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepository;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeporteServiceImpl implements DeporteService {

    @Autowired
    private DeporteRepository repository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<Deporte> findAll() {
        return repository.findAll();
    }

    @Override
    public Deporte findById(int id) {
        return repository.findById(id);
    }

    @Override
    public Deporte addDeporte(Deporte deporte) {
        return repository.addDeporte(deporte);
    }

    @Override
    public Deporte updateInstitucion(int idDeporte, String institucion) {
        return repository.updateInstitucion(idDeporte, institucion);
    }

    @Override
    public Deporte deleteDeporte(int idDeporte) {
        personaRepository.findAll();
        findAll();
        ArrayList<Persona> personas = (ArrayList<Persona>) personaRepository.filterByDeporte(idDeporte);
        Deporte deporte = findById(idDeporte);

        if (!personas.isEmpty()){
            for(Persona p : personas){
                personaRepository.updateDeporte(p.getIdPersona(), 0);
            }
            repository.deleteDeporte(idDeporte);
            return deporte;
        }
        repository.deleteDeporte(idDeporte);
        return deporte;

    }
}
