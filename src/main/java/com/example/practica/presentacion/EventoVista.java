package com.example.practica.presentacion;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component 
public class EventoVista {
    
    private EventoControlador eventoControlador;

    public void inicializarControlador(EventoControlador eventoControlador){
        this.eventoControlador = eventoControlador;
    }

    @EventListener
    public void simularClickAlIniciar(ApplicationReadyEvent evento) {
        eventoControlador.mensajeServicio();
    }

}
