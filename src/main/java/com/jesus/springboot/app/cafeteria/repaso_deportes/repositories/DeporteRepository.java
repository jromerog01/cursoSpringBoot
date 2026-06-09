package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;

import java.util.List;
import java.util.Set;

public interface DeporteRepository {

    public List<Deporte> findAll();
    public Deporte findById(int id);
    public Deporte addDeporte(Deporte deporte);
    public Deporte updateInstitucion(int idDeporte, String institucion);
    public Deporte deleteDeporte(int idDeporte);
    public Set<Integer> deportesValidos();



    }
