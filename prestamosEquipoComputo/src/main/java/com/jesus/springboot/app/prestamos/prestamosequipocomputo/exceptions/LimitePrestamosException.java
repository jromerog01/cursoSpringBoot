package com.jesus.springboot.app.prestamos.prestamosequipocomputo.exceptions;

public class LimitePrestamosException extends RuntimeException {
    public LimitePrestamosException(String message) {
        super(message);
    }
}
