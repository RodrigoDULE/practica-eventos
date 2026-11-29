package com.example.practica.presentacion.ventanas;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.example.practica.eventos.NotificacionEvento;
import com.example.practica.eventos.PantallasEvento;

import jakarta.annotation.PostConstruct;

@Component
public class controlador1 {
    private vista1 vista1; 
    private vista2 vista2; 

    controlador1(vista1 vista1, vista2 vista2){
        this.vista1 = vista1;
        this.vista2 = vista2;
    }

    //inicializamos los controladores
    @PostConstruct 
    private void inicializarConstructores(){
        vista1.inicializarControlador(this);
        vista2.inicializarControlador(this);
    } 

    @EventListener 
    private void lanzaPantallas(PantallasEvento evento){
        vista1.mostrarPantallaPrincipal();
        vista2.mostrarPantallaPrincipal();
    }
    
}