package com.reservas.modelo;

import java.time.Duration;
import java.util.List;

public class Restaurante {

    private final String nombre;
    private final List<Mesa> mesas;
    private final Duration duracionReserva;
    private final List<Turno> turnos;

    public Restaurante(String nombre, List<Mesa> mesas, Duration duracionReserva, List<Turno> turnos) {
        if (mesas == null || mesas.isEmpty()) throw new IllegalArgumentException("El restaurante necesita mesas");
        if (turnos == null || turnos.isEmpty())
            throw new IllegalArgumentException("Al menos debe de haber un turno");
        this.nombre = nombre;
        this.mesas = List.copyOf(mesas); // copia inmutable: nadie puede modificar la lista desde fuera
        this.duracionReserva = duracionReserva;
        this.turnos = List.copyOf(turnos);
    }

    public String getNombre() { return nombre; }
    public List<Mesa> getMesas() { return mesas; }
    public Duration getDuracionReserva() { return duracionReserva; }
    public List<Turno> getTurnos(){ return turnos;}
    public boolean estaAbierto(FranjaHoraria franja){
        return turnos.stream().anyMatch(t -> t.contiene(franja));
    }
}
