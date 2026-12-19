package com.reservas.modelo;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Intervalo [inicio, fin) que ocupa una reserva.
 */
public record FranjaHoraria(LocalDateTime inicio, Duration duracion) {

    public FranjaHoraria {
        if (inicio == null) throw new IllegalArgumentException("El inicio es obligatorio");
        if (duracion == null || duracion.isZero() || duracion.isNegative())
            throw new IllegalArgumentException("La duración debe ser positiva");
    }

    public LocalDateTime fin() {
        return inicio.plus(duracion);
    }

    /**
     * Dos franjas se solapan si una empieza antes de que acabe la otra.
     * Las franjas contiguas (una acaba a las 22:00 y otra empieza a las 22:00) NO se solapan.
     */
    public boolean solapaCon(FranjaHoraria otra) {
        return this.inicio.isBefore(otra.fin()) && otra.inicio.isBefore(this.fin());
    }
}
