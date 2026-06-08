package com.jesus.springboot.app.cafeteria.repaso_deportes.services;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;

import java.util.List;

public interface DeporteService {

    public List<Deporte> findAll();
    public Deporte findById(int id);
    public Deporte addDeporte(Deporte deporte);
    public Deporte updateInstitucion(int idDeporte, String institucion);
    public Deporte deleteDeporte(int idDeporte);

    }
