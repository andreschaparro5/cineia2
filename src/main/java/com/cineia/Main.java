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

/**
 * The Main class serves as the entry point for the Cineia application.
 * It extends the JavaFX Application class and is responsible for 
 * initializing the application, loading the main user interface, 
 * and configuring necessary services and data access objects.
 */
public class Main extends Application {
    
    /** 
     * The JsonDAO instance used for data access operations.
     */
    public static JsonDAO dao;
    
    /** 
     * The AppController instance that manages application logic.
     */
    public static AppController appCtrl;
    
    /** 
     * The AuthController instance that handles user authentication.
     */
    public static AuthController authCtrl;
    
    /** 
     * The AuthService instance that provides authentication services.
     */
    public static AuthService authService;
    
    /**
     * Global atribute english, Change the Language
     * */
    public static boolean english;
    
    /**
     * Global atribute bundleEs
     * */
    public static ResourceBundle bundleEs;
	
	/**
	 * Global atribute bundleEn
	 * */
	public static ResourceBundle bundleEn;
    
    /** 
     * Path to the users JSON file.
     */
    private Path USERS_FILE;
    
    /** 
     * Path to the movies JSON file.
     */
    private Path MOVIES_FILE;
    
    /** 
     * Path to the ratings JSON file.
     */
    private Path RATINGS_FILE;

    /**
     * The main entry point for the JavaFX application.
     * This method initializes the primary stage and loads the FXML layout.
     *
     * @param stage the primary stage for this application
     * @throws IOException if the FXML file cannot be found or loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        final URL fxmlUrl = getClass().getResource("views/main-view.fxml");
        
        if (fxmlUrl == null) {
            System.err.println("The FXML file could not be found");
            throw new IOException("FXML file not found");
        }
        
        config();
        
        // Loading the FXML
        Parent root = FXMLLoader.load(fxmlUrl);
        
        // Configure the scene
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("views/styles.css").toExternalForm());
        
        
        
        // Configure the stage (window)
        stage.setTitle("Cineia");
        stage.setScene(scene);
        stage.show();
    }
    
    /**
     * Configures the application by initializing file paths and 
     * creating instances of data access objects and controllers.
     */
    public void config() {
		try{
			Locale localeEs = new Locale("es");
			Locale localeEn = new Locale("en");
		
			Main.bundleEs = ResourceBundle.getBundle("com.cineia.i18n.messages", localeEs);
			Main.bundleEn = ResourceBundle.getBundle("com.cineia.i18n.messages", localeEn);
        
			Main.english = true;
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		
		
        try {
            this.USERS_FILE = Path.of("src/main/resources/com/cineia/data/users.json");
            this.MOVIES_FILE = Path.of("src/main/resources/com/cineia/data/movies.json");
            this.RATINGS_FILE = Path.of("src/main/resources/com/cineia/data/rating.json");
        } catch (Exception e) {
            System.out.println("No se pudo leer los json: " + e.getMessage());
        }
        
        if ((this.USERS_FILE != null) && (this.MOVIES_FILE != null) && (this.RATINGS_FILE != null)) {
            System.out.println("Se leyeron los json satisfcatoriamente en: cineia/src/main/resources/data/");
        }
        
        dao = new JsonDAO(USERS_FILE, MOVIES_FILE, RATINGS_FILE);
        authService = new AuthService(dao);
        authCtrl = new AuthController(authService);
        appCtrl = new AppController(dao);
    }

    /**
     * The main method that launches the JavaFX application.
     *
     * @param args command line arguments passed to the application
     */
    public static void main(String[] args) {
        launch(args);
    }
}
