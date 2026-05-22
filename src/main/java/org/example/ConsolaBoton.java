package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ConsolaBoton extends Application {

    @Override
    public void start(Stage stage) {

        Button boton = new Button("Haz clic aquí");

        // setOnAction recibe una lambda que se ejecuta cada vez que se pulsa el botón
        // el parámetro 'event' es el ActionEvent — por ahora no lo usamos, pero hay que declararlo
        boton.setOnAction(event -> System.out.println("¡Botón pulsado!"));

        VBox root = new VBox(boton);
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Ejercicio 2");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}