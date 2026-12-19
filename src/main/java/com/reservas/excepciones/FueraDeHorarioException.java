package com.reservas.excepciones;

public class FueraDeHorarioException extends RuntimeException{

    public FueraDeHorarioException(String mensaje){
        super(mensaje);
    }
}
