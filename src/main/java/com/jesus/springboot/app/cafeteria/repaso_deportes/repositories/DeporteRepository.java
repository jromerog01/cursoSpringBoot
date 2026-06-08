package com.jesus.springboot.app.cafeteria.repaso_deportes.repositories;

import com.jesus.springboot.app.cafeteria.repaso_deportes.models.Deporte;

import java.util.List;

public interface DeporteRepository {

    public List<Deporte> findAll();
    public Deporte findById(int id);
    public Deporte addDeporte(Deporte deporte);

}
