package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Toda app JavaFX extiende Application
public class Ventana extends Application {

    // start() es el método principal de JavaFX, equivale al main visual
    // recibe el Stage (la ventana) ya creado por el framework
    @Override
    public void start(Stage stage) {

        // Creamos un botón con texto
        Button boton = new Button("Haz clic aquí");

        // VBox es un contenedor que organiza los nodos en columna (vertical)
        // le pasamos el botón directamente en el constructor
        VBox root = new VBox(boton);

        // La Scene necesita un nodo raíz (el VBox) y unas dimensiones
        Scene scene = new Scene(root, 300, 200);

        // Configuramos y mostramos la ventana
        stage.setTitle("Ejercicio 1");
        stage.setScene(scene);
        stage.show();
    }

    // El main solo lanza el framework, que luego llama a start()
    public static void main(String[] args) {
        launch();
    }
}