package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;
import javafx.scene.control.Alert.*;

import com.cineia.controller.ValidationController;

import java.io.*;

import com.cineia.Main;

/**
 * Class that handles the registration process of the application.
 * It manages user input for registration fields and validates the data before submission.
 */
public class RegisterPage {
    
    @FXML
    private TextField idField;
    
    @FXML
    private Label idLabel;
    
    @FXML
    private Label messageErrorIdField;
    
    @FXML
    private TextField nombreField;
    
    @FXML
    private Label messageErrorNombreField;
    
    @FXML
    private TextField correoField;
    
    @FXML
    private Label messageErrorCorreoField;
    
    @FXML
    private PasswordField contrasenaField;
    
    @FXML
    private Label messageErrorContrasenaField;
    
    @FXML 
    private Text title;
    
    @FXML 
    private Label nameLabel;
    
    @FXML 
    private Label emailLabel;
    
    @FXML 
    private Label passwordLabel;
    
    @FXML 
    private Button button1;
    
    @FXML 
    private Button button2;
    
    @FXML private Label aboutLabel;
    @FXML private Label aboutTextLabel;
    @FXML private Label socialLabel;
    
    private String id;
    private String nombre;
    private String correo;
    private String password;
    
    private ValidationController validations = new ValidationController();
    
    /**
     * Initializes the registration page by setting the labels and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("auth.register"));
            idLabel.setText(Main.bundleEn.getString("user.id"));
            nameLabel.setText(Main.bundleEn.getString("user.name"));
            emailLabel.setText(Main.bundleEn.getString("user.email"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("auth.register"));
            button2.setText(Main.bundleEn.getString("menu.back"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            title.setText(Main.bundleEs.getString("auth.register"));
            idLabel.setText(Main.bundleEs.getString("user.id"));
            nameLabel.setText(Main.bundleEs.getString("user.name"));
            emailLabel.setText(Main.bundleEs.getString("user.email"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("auth.register"));
            button2.setText(Main.bundleEs.getString("menu.back"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }
    }
    
    /**
     * Collects user input data from the registration fields, validates the input,
     * and registers the user if all fields are correctly filled.
     *
     * @param event The ActionEvent triggered by the registration button click.
     */
    @FXML 
    protected void obtenerDatos(ActionEvent event) {
        if ((idField.getText().isEmpty()) &&
            (nombreField.getText().isEmpty()) &&
            (correoField.getText().isEmpty()) &&
            (contrasenaField.getText().isEmpty())) {
            messageErrorContrasenaField.setText(
                Main.english ? Main.bundleEn.getString("error.allFields") : Main.bundleEs.getString("error.allFields")
            );
            return;
        } else {
            messageErrorContrasenaField.setText("");
        }
        
        try {
            Integer.parseInt(idField.getText());
        } catch (Exception e) {
            messageErrorIdField.setText(
                Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
            );
            return;
        }
        
        messageErrorIdField.setText("");
        
        if (nombreField.getText().isEmpty()) {
            messageErrorNombreField.setText(
                Main.english ? Main.bundleEn.getString("validation.empty.name") : Main.bundleEs.getString("validation.empty.name")
            );
            return;
        } else {
            messageErrorNombreField.setText("");
        }
        
        if (correoField.getText().isEmpty()) {
            messageErrorCorreoField.setText(
                Main.english ? Main.bundleEn.getString("validation.empty.email") : Main.bundleEs.getString("validation.empty.email")
            );
            return;
        } else {
            messageErrorCorreoField.setText("");
        }
        
        if (contrasenaField.getText().isEmpty()) {
            messageErrorContrasenaField.setText(
                Main.english ? Main.bundleEn.getString("validation.empty.password") : Main.bundleEs.getString("validation.empty.password")
            );
            return;
        } else {
            messageErrorContrasenaField.setText("");
        }
        
        if (!validations.isValidEmail(correoField.getText())) {
            messageErrorCorreoField.setText(
                Main.english ? Main.bundleEn.getString("error.invalidEmail") : Main.bundleEs.getString("error.invalidEmail")
            );
            return;
        } else {
            messageErrorCorreoField.setText("");
        }
		id = idField.getText();
        nombre = nombreField.getText();
        correo = correoField.getText();
        password = contrasenaField.getText();
        
        String[] data = {id, nombre, correo, password};
        
        if(Main.authCtrl.registerUser(data)){
			alert(
				Main.english ? Main.bundleEn.getString("auth.register.success") : Main.bundleEs.getString("auth.register.success"),
				"info"
			);
		}else{
			alert(
				Main.english ? Main.bundleEn.getString("auth.register.failed") : Main.bundleEs.getString("auth.register.failed"),
				"error"
			);
		}
        
        Scene scene = idField.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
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

