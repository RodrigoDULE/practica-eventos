package com.example.practica.presentacion;

import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.example.practica.eventos.NotificacionEvento;
import com.example.practica.servicio.ServicioEvento;

import jakarta.annotation.PostConstruct;

@Component 
public class EventoControlador {
    private ServicioEvento servicioEvento;
    private EventoVista eventoVista;
    private final AtomicBoolean eventoProcesado = new AtomicBoolean(false);
    
    public EventoControlador(ServicioEvento servicioEvento, EventoVista eventoVista){
        this.servicioEvento = servicioEvento;
        this.eventoVista = eventoVista;
    }

    @PostConstruct 
    private void inicializarControladorVista(){
        eventoVista.inicializarControlador(this);
    }
    
    public void mensajeServicio(){
        System.out.println("Usuario hizo click dentro de eventoVista");
        servicioEvento.lanzarMensaje();
    }

    @EventListener
    public void mostrarMensajeEvento(NotificacionEvento evento) {
        if (!eventoProcesado.compareAndSet(false, true)) {
            return;
        }

        System.out.println("Hola desde evento");
        System.out.println("Mensaje obtenido del evento lanzado: \n" + evento.getmensjaString());
    }
}
