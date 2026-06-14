package com.jesus.springboot.app.pendientes.tareaspersonales.controllers;

import com.jesus.springboot.app.pendientes.tareaspersonales.exceptions.IdTareaInvalido;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ErrorControllerHandler {

    @ExceptionHandler(IdTareaInvalido.class)
    public Map<String, Object> idTareaInvalido(Exception ex){
        Map<String, Object> mapita = new HashMap<>();

        mapita.put("mensaje", ex.getMessage());
        mapita.put("advice", "Revisa el id de tu tarea");
        mapita.put("code", HttpStatus.NOT_FOUND);

        return mapita;
    }

}
