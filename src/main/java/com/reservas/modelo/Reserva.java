package com.reservas.modelo;

import java.util.UUID;

/**
 * Una reserva sí cambia de estado (se puede cancelar), así que es una clase normal.
 */
public class Reserva {

    private final UUID id;
    private final Cliente cliente;
    private final Mesa mesa;
    private final FranjaHoraria franja;
    private final int personas;
    private EstadoReserva estado;

    public Reserva(Cliente cliente, Mesa mesa, FranjaHoraria franja, int personas) {
        if (personas <= 0) throw new IllegalArgumentException("Debe haber al menos una persona");
        if (!mesa.admite(personas))
            throw new IllegalArgumentException("La mesa " + mesa.numero() + " no admite " + personas + " personas");
        this.id = UUID.randomUUID();
        this.cliente = cliente;
        this.mesa = mesa;
        this.franja = franja;
        this.personas = personas;
        this.estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar() {
        if (estado == EstadoReserva.CANCELADA)
            throw new IllegalStateException("La reserva ya estaba cancelada");
        estado = EstadoReserva.CANCELADA;
    }

    public boolean estaActiva() {
        return estado == EstadoReserva.CONFIRMADA;
    }

    /** ¿Esta reserva impide usar la mesa dada en la franja dada? */
    public boolean bloquea(Mesa otraMesa, FranjaHoraria otraFranja) {
        return estaActiva() && mesa.equals(otraMesa) && franja.solapaCon(otraFranja);
    }

    public UUID getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Mesa getMesa() { return mesa; }
    public FranjaHoraria getFranja() { return franja; }
    public int getPersonas() { return personas; }
    public EstadoReserva getEstado() { return estado; }
}
