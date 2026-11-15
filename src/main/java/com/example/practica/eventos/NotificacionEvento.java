package com.example.practica.eventos;

public class NotificacionEvento {
    private final String mensaje;

    public NotificacionEvento(String evento){
        this.mensaje = evento;
    }

    public String getmensjaString(){
        return mensaje;
    }
}
