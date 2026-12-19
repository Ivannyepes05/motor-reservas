package com.reservas.excepciones;

public class SinDisponibilidadException extends RuntimeException {
    public SinDisponibilidadException(String mensaje) {
        super(mensaje);
    }
}
