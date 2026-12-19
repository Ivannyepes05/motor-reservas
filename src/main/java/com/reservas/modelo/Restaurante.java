package com.reservas.modelo;

import java.time.Duration;
import java.util.List;

public class Restaurante {

    private final String nombre;
    private final List<Mesa> mesas;
    private final Duration duracionReserva;

    public Restaurante(String nombre, List<Mesa> mesas, Duration duracionReserva) {
        if (mesas == null || mesas.isEmpty()) throw new IllegalArgumentException("El restaurante necesita mesas");
        this.nombre = nombre;
        this.mesas = List.copyOf(mesas); // copia inmutable: nadie puede modificar la lista desde fuera
        this.duracionReserva = duracionReserva;
    }

    public String getNombre() { return nombre; }
    public List<Mesa> getMesas() { return mesas; }
    public Duration getDuracionReserva() { return duracionReserva; }
}
