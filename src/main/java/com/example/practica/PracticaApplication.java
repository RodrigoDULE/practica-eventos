package com.example.practica;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.practica.presentacion.EventoControlador;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

@SpringBootApplication
public class PracticaApplication {
	private final EventoControlador eventoControlador;

	PracticaApplication(EventoControlador eventoControlador){
		this.eventoControlador = eventoControlador;
	}

	public static void main(String[] args) {
		Application.launch(LanzadorJavaFX.class, args);
	}

	public static class LanzadorJavaFX extends Application {

		private static ConfigurableApplicationContext applicationContext;

		@Override
		public void init() throws Exception {
			// Create Spring application context
			SpringApplicationBuilder builder = new SpringApplicationBuilder(PracticaApplication.class);
			builder.headless(false);
			applicationContext = builder.run(getParameters().getRaw().toArray(new String[0]));
		}

		@Override
		public void start(Stage primaryStage) {
			// Initialize the application on the JavaFX thread
			Platform.runLater(() -> {
				applicationContext.getBean(PracticaApplication.class).iniciaControlador();
			});
		}

		@Override
		public void stop() throws Exception {
			applicationContext.close();
			Platform.exit();
		}
	}

	public void iniciaControlador(){
		Platform.runLater(() -> {
			eventoControlador.muestraPantalla();
		});
	}
}
