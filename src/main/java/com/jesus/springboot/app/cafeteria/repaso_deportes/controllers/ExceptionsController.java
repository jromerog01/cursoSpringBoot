package com.jesus.springboot.app.cafeteria.repaso_deportes.controllers;

import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdDeporteInvalidoException;
import com.jesus.springboot.app.cafeteria.repaso_deportes.exceptions.IdPersonaInvalidoException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionsController{

    @ExceptionHandler(IdPersonaInvalidoException.class)
    public Map<String, Object> idPersonaInvalidoException(Exception ex ){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("Date", new Date());
        mapita.put("Message", ex.getMessage());
        mapita.put("Advice", "El ID que ingresaste para persona no existe, es invalido");

        return mapita;
    }

    @ExceptionHandler(IdDeporteInvalidoException.class)
    public Map<String, Object> idDeporteInvalidoException(Exception ex ){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("Date", new Date());
        mapita.put("Message", ex.getMessage());
        mapita.put("Advice", "El ID que ingresaste para deporte no existe, es invalido");
//        mapita.put("Code", Htt);


        return mapita;
    }



}
