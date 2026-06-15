package com.jesus.springboot.app.prestamos.prestamosequipocomputo.controllers;

import com.jesus.springboot.app.prestamos.prestamosequipocomputo.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ErrorHandlerController {

    @ExceptionHandler(IdEquipoInvalidoException.class)
    public Map<String, Object> idEquipoInvalido(Exception ex){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("error", "el id del equipo es invalido");
        mapita.put("mensaje", ex.getMessage());
        mapita.put("codigo", HttpStatus.INTERNAL_SERVER_ERROR);

        return mapita;
    }

    @ExceptionHandler(IdUsusarioInvalidoException.class)
    public Map<String, Object> idUsuarioInvalido(Exception ex){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("error", "el id del usuario es invalido");
        mapita.put("mensaje", ex.getMessage());
        mapita.put("codigo", HttpStatus.INTERNAL_SERVER_ERROR);

        return mapita;
    }

    @ExceptionHandler(IdPrestamoInvalidoException.class)
    public Map<String, Object> idPrestamoInvalido(Exception ex){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("error", "el id del prestamo es invalido XdXd");
        mapita.put("mensaje", ex.getMessage());
        mapita.put("codigo", HttpStatus.INTERNAL_SERVER_ERROR);

        return mapita;
    }

    @ExceptionHandler(EquipoNoDisponibleException.class)
    public Map<String, Object> equipoNoDisponible(Exception ex){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("error", "el equipo no esta disponible para reserva");
        mapita.put("mensaje", ex.getMessage());
        mapita.put("codigo", HttpStatus.INTERNAL_SERVER_ERROR);

        return mapita;
    }

    @ExceptionHandler(LimitePrestamosException.class)
    public Map<String, Object> limitePrestamos(Exception ex){
        Map<String, Object> mapita = new HashMap<>();
        mapita.put("error", "El usuario tiene el limite de prestamos permitidos, no puede hacer un prestamo nuevo");
        mapita.put("mensaje", ex.getMessage());
        mapita.put("codigo", HttpStatus.INTERNAL_SERVER_ERROR);

        return mapita;
    }




}
