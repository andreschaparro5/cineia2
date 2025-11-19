package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.text.Text;
import javafx.scene.*;

import java.io.*;
import java.net.URL;
import com.cineia.Main;

/**
 * Controller for the main page of the application.
 * It manages user interactions related to logging in, registering, changing the language,
 * and exiting the application.
 */
public class MainPage {
    
    @FXML
    private Hyperlink hyperlink1; // Button for registration
    
    @FXML
    private Hyperlink hyperlink2;
    
    @FXML
    private Hyperlink hyperlink3; // Button for changing language
    
    @FXML
    private Hyperlink hyperlink4; // Button for exiting the application
    
    @FXML private Label aboutLabel;
    @FXML private Label aboutTextLabel;
    @FXML private Label socialLabel;

    @FXML
    private Text title;
    
    @FXML
    private TextField idField;
    
    @FXML
    private Label passwordLabel;
    
    @FXML
    private PasswordField contrasenaField;

    @FXML
    private Label messageErrorField;
    
    @FXML
    private Button button1;
    
    private String id;
    private String password;
    
    /**
     * Initializes the main page by setting the button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            hyperlink1.setText(Main.bundleEn.getString("menu.register"));
            hyperlink2.setText(Main.bundleEn.getString("menu.reports"));
            hyperlink3.setText(Main.bundleEn.getString("menu.change"));
            hyperlink4.setText(Main.bundleEn.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
            title.setText(Main.bundleEn.getString("auth.login"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("auth.login"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            hyperlink1.setText(Main.bundleEs.getString("menu.register"));
            hyperlink2.setText(Main.bundleEs.getString("menu.reports"));
            hyperlink3.setText(Main.bundleEs.getString("menu.change"));
            hyperlink4.setText(Main.bundleEs.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
            title.setText(Main.bundleEs.getString("auth.login"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("auth.login"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }
    }
    
    /**
     * Toggles the language preference between English and Spanish
     * and updates the button texts accordingly.
     *
     * @param event The ActionEvent triggered by the change language button click.
     */
    @FXML 
    protected void change(ActionEvent event) {
        Main.english = !Main.english;
        
        if (Main.english) {
            hyperlink1.setText(Main.bundleEn.getString("menu.register"));
            hyperlink2.setText(Main.bundleEn.getString("menu.reports"));
            hyperlink3.setText(Main.bundleEn.getString("menu.change"));
            hyperlink4.setText(Main.bundleEn.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
            title.setText(Main.bundleEn.getString("auth.login"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("auth.login"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            hyperlink1.setText(Main.bundleEs.getString("menu.register"));
            hyperlink2.setText(Main.bundleEs.getString("menu.reports"));
            hyperlink3.setText(Main.bundleEs.getString("menu.change"));
            hyperlink4.setText(Main.bundleEs.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
            title.setText(Main.bundleEs.getString("auth.login"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("auth.login"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }

    }
    
    /**
     * Navigates to the registration page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the register button click.
     */
    @FXML 
    protected void register(ActionEvent event) {
        try {
            // Load the new FXML page
            URL fxmlUrl = getClass().getResource("/com/cineia/views/register.fxml");
            
            if (fxmlUrl == null) {
                throw new IOException("FXML file not found");
            }
            
            Parent registerPage = FXMLLoader.load(fxmlUrl);
            
            // Get the current scene
            Scene now = hyperlink1.getScene();
            
            // Change the scene
            now.setRoot(registerPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the reports page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the reports button click.
     */
    @FXML 
    protected void reports(ActionEvent event) {
        Scene scene = hyperlink2.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/reports.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Exits the application when the exit button is clicked.
     *
     * @param event The ActionEvent triggered by the exit button click.
     */
    @FXML 
    protected void exit(ActionEvent event) {
        System.exit(0); // Exit the application
    }

    /**
     * Collects user input data for login, validates the credentials,
     * and navigates to the main menu if the login is successful.
     *
     * @param event The ActionEvent triggered by the login button click.
     */
    @FXML 
    protected void obtenerDatos(ActionEvent event) {
        id = idField.getText();
        password = contrasenaField.getText();
        
        String[] credentials = {id, password};
        
        String message = Main.authCtrl.login(credentials);
        /* TODO: Arreglar esto: no valida correctamente si el id es correcto o no
         * Validar si se logro logear el usuario o ver que queda mejor, preguntar en el grupo */
        if (message == null) {
            messageErrorField.setText(
                Main.english ? Main.bundleEn.getString("validation.id") : Main.bundleEs.getString("validation.id")
            );
            return;
        } else {
            messageErrorField.setText("");
            alert(
				Main.english ? Main.bundleEn.getString("auth.login.success")+", Welcome "+Main.authService.getCurrentUser().getName() : Main.bundleEs.getString("auth.login.success")+", Bienvenido "+Main.authService.getCurrentUser().getName(),
				"info"
            );
        }
        
        Scene scene = idField.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void alert(String message, String type){
		Alert alert;
		switch(type){
			case "error":
				alert = new Alert(AlertType.ERROR);
				break;
			case "info":
				alert = new Alert(AlertType.INFORMATION);
				break;
			case "warning":
				alert = new Alert(AlertType.WARNING);
				break;
			case "option":
				alert = new Alert(AlertType.CONFIRMATION);
				break;
			default:
				alert = new Alert(AlertType.INFORMATION);
				break;
		}
		
		alert.setTitle("Información");
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}

    /**
     * Navigates back to the main view when the back button is clicked.
     */
    @FXML 
    protected void back() {
        Scene scene = idField.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
