package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MensajeVentana extends Application {

    @Override
    public void start(Stage stage) {

        // Label es una etiqueta de texto, no interactiva
        Label mensaje = new Label("Pulsa el botón para ver el mensaje");

        Button boton = new Button("Haz clic aquí");

        // Al pulsar el botón, actualizamos el texto del label directamente
        // setText() cambia lo que se muestra en pantalla en tiempo real
        boton.setOnAction(event -> mensaje.setText("¡Hola! Este es el mensaje nuevo"));

        // Metemos los dos nodos en el VBox — primero el label, luego el botón
        VBox root = new VBox(10, mensaje, boton); // el 10 es el espacio entre elementos
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Ejercicio 3");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}