package com.reservas.modelo;

public record Cliente(String nombre, String telefono) {

    public Cliente {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio");
        if (telefono == null || telefono.isBlank()) throw new IllegalArgumentException("El teléfono es obligatorio");
    }
}
