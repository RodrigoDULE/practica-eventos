package com.example.practica.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.example.practica.eventos.NotificacionEvento;
import com.example.practica.eventos.PantallasEvento;

@Service 
public class ServicioEvento {
    
    private ApplicationEventPublisher publicarEvento;

    @Autowired 
    public ServicioEvento(ApplicationEventPublisher publicarEvento){
        this.publicarEvento = publicarEvento;
    }

    public void lanzarMensaje(String mensajString){
        publicarEvento.publishEvent(new NotificacionEvento("Bienvenido Usuario. " + mensajString));
        publicarEvento.publishEvent(new PantallasEvento());
    }
}
