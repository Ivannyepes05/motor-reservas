package com.reservas.modelo;

/**
 * Una mesa del restaurante. Es inmutable: un record basta.
 */
public record Mesa(int numero, int capacidad) {

    public Mesa {
        if (numero <= 0) throw new IllegalArgumentException("El número de mesa debe ser positivo");
        if (capacidad <= 0) throw new IllegalArgumentException("La capacidad debe ser positiva");
    }

    public boolean admite(int personas) {
        return personas <= capacidad;
    }
}
