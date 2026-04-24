package com.jesus.springboot.app.prestamos.prestamosequipocomputo.exceptions;

public class EquipoNoDisponibleException extends RuntimeException {
    public EquipoNoDisponibleException(String message) {
        super(message);
    }
}
