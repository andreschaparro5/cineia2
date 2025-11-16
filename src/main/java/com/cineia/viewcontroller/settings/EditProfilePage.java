package com.cineia.viewcontroller.settings;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.text.Text;

import java.io.IOException;

import com.cineia.Main;
import com.cineia.controller.ValidationController;

/**
 * Controller for the edit profile view of the application.
 * It manages user interactions related to editing the user's profile information,
 * including updating the user ID, name, email, and password.
 */
public class EditProfilePage {

    @FXML
    private Button button1; // Button to confirm changes

    @FXML
    private Button button2; // Button to go back

    @FXML
    private Text title; // Title of the page

    @FXML
    private Label oldIdLabel; // Label for the old user ID

    @FXML
    private TextField oldIdField; // Text field for the old user ID

    @FXML
    private Label messageErrorOldIdField; // Error message for old user ID

    @FXML
    private Label newIdLabel; // Label for the new user ID

    @FXML
    private TextField newIdField; // Text field for the new user ID

    @FXML
    private Label messageErrorNewIdField; // Error message for new user ID

    @FXML
    private Label nameLabel; // Label for the user's name

    @FXML
    private TextField nombreField; // Text field for the user's name

    @FXML
    private Label messageErrorNombreField; // Error message for the user's name

    @FXML
    private Label emailLabel; // Label for the user's email

    @FXML
    private TextField correoField; // Text field for the user's email

    @FXML
    private Label messageErrorCorreoField; // Error message for the user's email

    @FXML
    private Label passwordLabel; // Label for the user's password

    @FXML
    private PasswordField contrasenaField; // Password field for the user's password

    @FXML
    private Label messageErrorContrasenaField; // Error message for the user's password

    @FXML
    private Label messageErrorField; // General error message label
	
	private ValidationController validations = new ValidationController();
	
    /**
     * Initializes the edit profile page by setting the labels and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("settings.edit.profile"));
            oldIdLabel.setText(Main.bundleEn.getString("profile.oldId"));
            newIdLabel.setText(Main.bundleEn.getString("profile.newId"));
            nameLabel.setText(Main.bundleEn.getString("user.name"));
            emailLabel.setText(Main.bundleEn.getString("user.email"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("settings.edit.profile"));
            oldIdLabel.setText(Main.bundleEs.getString("profile.oldId"));
            newIdLabel.setText(Main.bundleEs.getString("profile.newId"));
            nameLabel.setText(Main.bundleEs.getString("user.name"));
            emailLabel.setText(Main.bundleEs.getString("user.email"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    /**
     * Validates the input fields and updates the user's profile information
     * when the confirm button is clicked.
     *
     * @param event The ActionEvent triggered by the confirm button click.
     */
    @FXML
    protected void editProfile(ActionEvent event) {
		String oldId = oldIdField.getText();
		String newId = newIdField.getText();
		String nombre = nombreField.getText();
		String correo = correoField.getText();
		String contrasena = contrasenaField.getText();
		
		String[] inputs = {oldId, newId, nombre, correo, contrasena};
		
        if(!validations.areInputsValid(inputs)) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyFields")
                    : Main.bundleEs.getString("error.emptyFields"));
            return;
        } else {
            messageErrorField.setText("");
        }

        try {
            Integer.parseInt(oldIdField.getText());
        } catch (Exception e) {
            messageErrorOldIdField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorOldIdField.setText("");

        try {
            Integer.parseInt(newIdField.getText());
        } catch (Exception e) {
            messageErrorNewIdField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorNewIdField.setText("");
        
        

        if (nombreField.getText().isEmpty()) {
            messageErrorNombreField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyName")
                    : Main.bundleEs.getString("error.emptyName"));
            return;
        } else {
            messageErrorNombreField.setText("");
        }

        if (!validations.isValidEmail(correoField.getText())) {
            messageErrorCorreoField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidEmail")
                    : Main.bundleEs.getString("error.invalidEmail"));
            return;
        } else {
            messageErrorCorreoField.setText("");
        }

        if (contrasenaField.getText().isEmpty()) {
            messageErrorContrasenaField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyPassword")
                    : Main.bundleEs.getString("error.emptyPassword"));
            return;
        } else {
            messageErrorContrasenaField.setText("");
        }

        String[] data = {
                oldIdField.getText(),
                newIdField.getText(),
                nombreField.getText(),
                correoField.getText(),
                contrasenaField.getText()
        };
        
        alert(
			Main.appCtrl.editProfile(
			Main.appCtrl.getAuthController().getAuthService().getCurrentUser(),
			data),
			"info"
		);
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
     * Navigates back to the settings page when the back button is clicked.
     *
     * @param event The ActionEvent triggered by the back button click.
     */
    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/settings.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
