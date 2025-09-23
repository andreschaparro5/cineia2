package com.cineia;

import javafx.application.*;
import javafx.scene.*;
import javafx.stage.*;
import javafx.fxml.*;

import java.io.*;
import java.net.URL;
import java.util.*;
import java.nio.file.Path;

import com.cineia.service.*;
import com.cineia.controller.AppController;
import com.cineia.controller.AuthController;
import com.cineia.persistence.*;

public class Main extends Application {
	public static JsonDAO dao;
	public static AppController appCtrl;
	public static AuthController authCtrl;
	public static AuthService authService;
	
	private Path USERS_FILE;
	private Path MOVIES_FILE;
	private Path RATINGS_FILE;

	@Override
	public void start(Stage stage) throws IOException {
		final URL fxmlUrl = getClass().getResource("views/main-view.fxml");
		
		if (fxmlUrl == null) {
			System.err.println("No se pudo encontrar el archivo FXML");
			System.err.println("Buscando en: views/main-view.fxml");
			throw new IOException("Archivo FXML no encontrado");
		}
		
		System.out.println("Archivo FXML encontrado: " + fxmlUrl);
		
		// Cargando el fxml
		Parent root = FXMLLoader.load(fxmlUrl);
        
		// Configurar la escena
		Scene scene = new Scene(root, 800, 600);
		scene.getStylesheets().add(getClass().getResource("views/styles.css").toExternalForm());
		
		config();
		
		// Configurar el escenario (ventana)
		stage.setTitle("Cineia");
		stage.setScene(scene);
		stage.show();
	}
	
	public void config(){
		try{
			this.USERS_FILE = Path.of("cineia/src/main/resources/data/users.json");
			this.MOVIES_FILE = Path.of("cineia/src/main/resources/data/movies.json");
			this.RATINGS_FILE = Path.of("cineia/src/main/resources/data/rating.json");
		} catch(Exception e){
			System.out.println("No se pudo leer los json: "+e.getMessage());
		}
		if((this.USERS_FILE != null) && (this.MOVIES_FILE != null) && (this.RATINGS_FILE != null)){
			System.out.println("Se leyeron los json satisfcatoriamente en: cineia/src/main/resources/data/");
		}
		
		
		
		dao = new JsonDAO(USERS_FILE, MOVIES_FILE, RATINGS_FILE);
		authService = new AuthService(dao);
		authCtrl = new AuthController(authService);
		appCtrl = new AppController(dao);
	}

	public static void main(String[] args) {
		launch(args);
	}
}





