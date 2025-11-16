package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the main view of the application that handles user login functionality.
 * It manages the user interface for logging in and navigating back to the previous screen.
 */
public class LoginPage {
    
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
    
    @FXML
    private Button button2;
    
    private String id;
    private String password;
    
    @FXML private Label aboutLabel;
    @FXML private Label aboutTextLabel;
    @FXML private Label socialLabel;
    
    /**
     * Initializes the login page by setting the title, password label, and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("auth.login"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("auth.login"));
            button2.setText(Main.bundleEn.getString("menu.back"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            title.setText(Main.bundleEs.getString("auth.login"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("auth.login"));
            button2.setText(Main.bundleEs.getString("menu.back"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }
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
