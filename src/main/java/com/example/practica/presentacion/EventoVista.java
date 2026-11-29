package com.example.practica.presentacion;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

@Component
public class EventoVista {

    private EventoControlador eventoControlador;
    private Stage stage;
    private Scene scene;
    private boolean inicializado = false;

    @FXML 
    private Button botonEvento;
    @FXML 
    private TextField CampoTexto;

    private void inicializarPantalla() {
        if (inicializado) {
            return;
        }

        // crea UI solo si estamos en el hilo de JAVAFX
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(this::inicializarPantalla);
            return;
        }

        try {

            if (stage == null) {
                // GEnerado por IA
                stage = new Stage();
                // GEnerado por IA
            }
            stage.setTitle("Catalogo Mezicuil");

            // Cargamos el fxml que tiene que ver con esta ventana
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pantalla-botones.fxml"));
            loader.setController(this); // le estamos diciendo a javafx que esta clase es la que controla el fxml
            // GEnerado por IA
            scene = new Scene(loader.load());
            stage.setScene(scene);

            // solicitamos un nuevo recalculo de diseño en la raiz de la escena
            scene.getRoot().requestLayout();

            inicializado = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarPantallaPrincipal() {
        inicializarPantalla();

        stage.show();
    }

    public void inicializarControlador(EventoControlador eventoControlador) {
        this.eventoControlador = eventoControlador;
    }

    @FXML 
    public void handleBooton(){
        if(eventoControlador != null){
            System.out.println("Click dento del metodo del boton");
            eventoControlador.mensajeServicio(CampoTexto.getText());
        }else{
            System.out.println("No se pudo mandar mensjae de lanzador");
            return ;
        }
    }

    public void mostrarMensaje(String mensaje) {
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(() -> this.mostrarMensaje(mensaje));
            return;
        }

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
