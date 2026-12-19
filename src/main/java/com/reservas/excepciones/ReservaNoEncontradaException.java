package com.reservas.excepciones;

import java.util.UUID;

public class ReservaNoEncontradaException extends RuntimeException {
    public ReservaNoEncontradaException(UUID id) {
        super("No existe la reserva " + id);
    }
}
