package com.cineia.viewcontroller.settings;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;

import com.cineia.Main;

/**
 * Controller for the account deletion view.
 * This class handles the user interface for deleting an account,
 * including input validation and navigation between views.
 */
public class DeleteAccountPage {

    @FXML
    private Button button1; // Button to confirm account deletion

    @FXML
    private Button button2; // Button to go back to the previous view

    @FXML
    private Text title; // Title text for the deletion page

    @FXML
    private Label idLabel; // Label for the account ID input field

    @FXML
    private TextField idField; // Input field for the account ID

    @FXML
    private Text passwordLabel; // Label for the password input field

    @FXML
    private PasswordField contrasenaField; // Input field for the password

    @FXML
    private Label messageErrorField; // Label to display error messages

    /**
     * Initializes the view by setting the text for labels and buttons
     * based on the selected language (English or Spanish).
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("auth.delete.account"));
            idLabel.setText(Main.bundleEn.getString("account.id"));
            passwordLabel.setText(Main.bundleEn.getString("auth.password"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("auth.delete.account"));
            idLabel.setText(Main.bundleEs.getString("account.id"));
            passwordLabel.setText(Main.bundleEs.getString("auth.password"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    /**
     * Handles the account deletion process when the confirm button is clicked.
     * Validates the input fields and calls the deleteAccount method from the
     * authentication controller. Navigates to the main page if the current user
     * is deleted, otherwise returns to the settings page.
     *
     * @param event the action event triggered by clicking the confirm button
     */
    @FXML
    protected void deleteAccount(ActionEvent event) {
        Scene scene = button1.getScene();

        if (idField.getText().isEmpty()) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyId")
                    : Main.bundleEs.getString("error.emptyId"));
            return;
        } else {
            messageErrorField.setText("");
        }

        try {
            Integer.parseInt(idField.getText());
        } catch (Exception e) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidId")
                    : Main.bundleEs.getString("error.invalidId"));
            return;
        }
        messageErrorField.setText("");

        if (contrasenaField.getText().isEmpty()) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.emptyPassword")
                    : Main.bundleEs.getString("error.emptyPassword"));
            return;
        } else {
            messageErrorField.setText("");
        }

        String[] data = {
                idField.getText(),
                contrasenaField.getText()
        };

        Main.authCtrl.deleteAccount(data);

        // If the current user is deleted, navigate to the main page
        if(Main.authService.getCurrentUser() == null) {
			
			alert(
				Main.english
                    ? Main.bundleEn.getString("auth.delete.success")
                    : Main.bundleEs.getString("auth.delete.success"),
				"info"
			);
			
            try {
                Parent appPage = FXMLLoader.load(
                        getClass().getResource("/com/cineia/views/main-view.fxml")
                );
                scene.setRoot(appPage);
                return;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        alert(
			Main.english
                    ? Main.bundleEn.getString("auth.delete.failed")
                    : Main.bundleEs.getString("auth.delete.failed"),
			"error"
        );

        try {
            Parent appPage = FXMLLoader.load(
                    getClass().getResource("/com/cineia/views/settings.fxml")
            );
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
     * Navigates back to the previous settings page when the back button is clicked.
     *
     * @param event the action event triggered by clicking the back button
     */
    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(
                    getClass().getResource("/com/cineia/views/settings.fxml")
            );
            scene.setRoot(appPage);
            } catch (IOException e) {
				e.printStackTrace();
        }
    }
}

