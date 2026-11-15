package com.example.practica.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.example.practica.eventos.NotificacionEvento;
import com.example.practica.presentacion.EventoControlador;

@Service 
public class ServicioEvento {
    
    private ApplicationEventPublisher publicarEvento;

    @Autowired 
    public ServicioEvento(ApplicationEventPublisher publicarEvento){
        this.publicarEvento = publicarEvento;
    }

    public void lanzarMensaje(){
        publicarEvento.publishEvent(new NotificacionEvento("Lanzando publicacion para que se ejecute el evento dentro de controlador"));
    }
}
