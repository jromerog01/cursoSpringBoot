package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Persona;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.PersonaDTO;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.DeporteRepository;
import com.jesus.springboot.app.cafeteria.repaso_deportes.repositories.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository repository;

    @Autowired
    private DeporteRepository deporteRepository;

    private ArrayList<PersonaDTO> personasMapeadas = new ArrayList<>();

    @Override
    public List<Persona> findAll() {
        return repository.findAll();
    }

    @Override
    public Persona findById(int id) {
        return repository.findById(id);
    }

    public void mapearPersonaDeporte(){
        for (Persona p : findAll()){
            Deporte deporte = deporteRepository.findById(p.getIdDeporte());

            personasMapeadas.add(new PersonaDTO(
                    p.getNombre() + " " + p.getApellido(),
                    p.getFacultad(),
                    p.getIdDeporte() == 0 ? "Ninguno" : deporte.getNombre(),
                    p.getIdDeporte() == 0 ? "No aplica" : deporte.getInstitucion()
            ));
        }
    }

    public List<PersonaDTO> getMapeados(){
        mapearPersonaDeporte();
        return personasMapeadas;
    }

    @Override
    public Persona addPersona(Persona persona) {
        return repository.addPersona(persona);
    }
}
