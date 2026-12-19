package com.reservas.repositorio;

import com.reservas.modelo.Reserva;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class ReservaRepositoryEnMemoria implements ReservaRepository {

    private final Map<UUID, Reserva> reservas = new HashMap<>();

    @Override
    public void guardar(Reserva reserva) {
        reservas.put(reserva.getId(), reserva);
    }

    @Override
    public Optional<Reserva> buscarPorId(UUID id) {
        return Optional.ofNullable(reservas.get(id));
    }

    @Override
    public List<Reserva> buscarTodas() {
        return new ArrayList<>(reservas.values());
    }
}
