package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdDeporteInvalidoException;
import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.*;

@Repository
public class DeporteRepositoryJsonImpl implements DeporteRepository {

    private ArrayList<Deporte> deportes;

    @Override
    public List<Deporte> findAll() {
        if (deportes == null){
            Resource resource = new ClassPathResource("/json/deportes.json");
            ObjectMapper objectMapper = new ObjectMapper();

            try {
                deportes = new ArrayList<>(Arrays.asList(objectMapper.readValue(resource.getInputStream(), Deporte[].class)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }

        return deportes;
    }

    @Override
    public Deporte findById(int id) {
        if (id == 0){
            return findById(99);
        }

        for (Deporte d : findAll()){
            if (d.getIdDeporte() == id){
                return d;
            }
        }
        throw new IdDeporteInvalidoException("id del deporte invalido xd");
    }

    @Override
    public Deporte addDeporte(Deporte deporte) {
        deportes.add(deporte);
        return deporte;
    }

    @Override
    public Deporte updateInstitucion(int idDeporte, String institucion) {
        for (Deporte d : deportes){
            if (d.getIdDeporte() == idDeporte){
                d.setInstitucion(institucion);
                return d;
            }
        }
        throw new IdDeporteInvalidoException("Tu idDeporte no existe");
    }

    @Override
    public Deporte deleteDeporte(int idDeporte) {
        for (Deporte d : deportes){
            if (d.getIdDeporte() == idDeporte){
                deportes.remove(d);
                return d;
            }
        }
        throw new IdDeporteInvalidoException("No existe el depote que quieres eliminar");
    }

    @Override
    public Set<Integer> deportesValidos(){
        Set<Integer> validos = new HashSet<>();

        for (Deporte d : deportes){
            validos.add(d.getIdDeporte());
        }

        return validos;

    }
}
