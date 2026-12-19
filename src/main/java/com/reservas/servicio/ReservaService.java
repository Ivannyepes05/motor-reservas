package com.reservas.servicio;

import com.reservas.excepciones.ReservaNoEncontradaException;
import com.reservas.excepciones.SinDisponibilidadException;
import com.reservas.modelo.Cliente;
import com.reservas.modelo.FranjaHoraria;
import com.reservas.modelo.Mesa;
import com.reservas.modelo.Reserva;
import com.reservas.modelo.Restaurante;
import com.reservas.repositorio.ReservaRepository;
import com.reservas.excepciones.FueraDeHorarioException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/**
 * Aquí vive la lógica de negocio. No sabe nada de bases de datos ni de HTTP:
 * eso hace que sea fácil de testear y de reutilizar en la fase 2 con Spring.
 */
public class ReservaService {

    private final Restaurante restaurante;
    private final ReservaRepository repositorio;

    public ReservaService(Restaurante restaurante, ReservaRepository repositorio) {
        this.restaurante = restaurante;
        this.repositorio = repositorio;
    }

    /** Mesas con capacidad suficiente y libres en esa franja. */
    public List<Mesa> mesasDisponibles(int personas, FranjaHoraria franja) {
        List<Reserva> reservas = repositorio.buscarTodas();
        return restaurante.getMesas().stream()
                .filter(mesa -> mesa.admite(personas))
                .filter(mesa -> reservas.stream().noneMatch(r -> r.bloquea(mesa, franja)))
                .toList();
    }

    /**
     * Reserva la mesa libre MÁS PEQUEÑA que quepa, para no gastar una mesa de 8
     * en una pareja.
     */
    public Reserva reservar(Cliente cliente, int personas, LocalDateTime inicio) {
        FranjaHoraria franja = new FranjaHoraria(inicio, restaurante.getDuracionReserva());

        if(!restaurante.estaAbierto(franja))
            throw new FueraDeHorarioException("El restaurante est cerrado el " + inicio);

        Mesa mesa = mesasDisponibles(personas, franja).stream()
                .min(Comparator.comparingInt(Mesa::capacidad))
                .orElseThrow(() -> new SinDisponibilidadException(
                        "No hay mesa para " + personas + " personas el " + inicio));

        Reserva reserva = new Reserva(cliente, mesa, franja, personas);
        repositorio.guardar(reserva);
        return reserva;
    }

    public void cancelar(UUID idReserva) {
        Reserva reserva = repositorio.buscarPorId(idReserva)
                .orElseThrow(() -> new ReservaNoEncontradaException(idReserva));
        reserva.cancelar();
        repositorio.guardar(reserva);
    }
}
