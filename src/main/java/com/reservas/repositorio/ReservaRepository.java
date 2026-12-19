package com.reservas.repositorio;

import com.reservas.modelo.Reserva;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Interfaz para guardar reservas. Hoy la implementamos en memoria;
 * en la fase 3 haremos otra implementación con PostgreSQL sin tocar el servicio.
 */
public interface ReservaRepository {

    void guardar(Reserva reserva);

    Optional<Reserva> buscarPorId(UUID id);

    List<Reserva> buscarTodas();
}
