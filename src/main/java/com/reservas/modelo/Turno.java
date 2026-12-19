package com.reservas.modelo;

import java.time.LocalTime;

public record Turno(LocalTime apertura, LocalTime cierre) {
    public Turno{
        if(apertura == null || cierre == null)
            throw new IllegalArgumentException("Apertura y cierre son obligatorios");
        if(!apertura.isBefore(cierre))
            throw new IllegalArgumentException("La apertura debe ser antes del cierre");
    }

    public boolean contiene(FranjaHoraria franja){
        boolean mismoDia = franja.inicio().toLocalDate().equals(franja.fin().toLocalDate());

        LocalTime inicio = franja.inicio().toLocalTime();
        LocalTime fin = franja.fin().toLocalTime();

        return mismoDia && !inicio.isBefore(apertura) && !fin.isAfter(cierre);


    }
}
