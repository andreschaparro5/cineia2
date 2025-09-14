package com.cineia;

import javafx.application.*;
import javafx.scene.*;
import javafx.stage.*;
import javafx.fxml.*;

import java.io.*;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
		URL fxmlUrl = getClass().getResource("views/main-view.fxml");
        
        if (fxmlUrl == null) {
            System.err.println("No se pudo encontrar el archivo FXML");
            System.err.println("Buscando en: co/edu/uptc/views/main-view.fxml");
            throw new IOException("Archivo FXML no encontrado");
        }
        
        System.out.println("Archivo FXML encontrado: " + fxmlUrl);
		
		// Cargando el fxml
        Parent root = FXMLLoader.load(fxmlUrl);
        
        // Configurar la escena
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("views/styles.css").toExternalForm());
        
        // Configurar el escenario (ventana)
        stage.setTitle("Aplicación JavaFX Ejemplo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
