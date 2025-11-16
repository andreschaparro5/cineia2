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
 * Controller for the view of the application that handles movie rating functionality.
 * It manages user input for movie ID and rating stars, validates the data, and submits the rating.
 */
public class RateMoviePage {
    
    @FXML
    private Text title;
    
    @FXML
    private Label movieIdLabel;
    
    @FXML
    private Label startsLabel;
    
    @FXML
    private Button button1;
    
    @FXML
    private Button button2;
    
    @FXML
    private TextField idField;
    
    @FXML
    private TextField startsField;
    
    @FXML
    private Label messageErrorField;
    
    /**
     * Initializes the rating page by setting the labels and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("menu.rate"));
            movieIdLabel.setText(Main.bundleEn.getString("movie.id"));
            startsLabel.setText(Main.bundleEn.getString("rate.stars"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("menu.rate"));
            movieIdLabel.setText(Main.bundleEs.getString("movie.id"));
            startsLabel.setText(Main.bundleEs.getString("rate.stars"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }
    
    /**
     * Collects user input data for movie ID and rating stars, validates the input,
     * and submits the rating if all fields are correctly filled.
     *
     * @param event The ActionEvent triggered by the rating button click.
     */
    @FXML 
    protected void obtenerDatos(ActionEvent event) {
        try {
            Integer.parseInt(idField.getText());
        } catch (Exception e) {
            messageErrorField.setText(
                Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
            );
            e.printStackTrace();
            return;
        }
        
        messageErrorField.setText("");
        
        try {
            Integer.parseInt(startsField.getText());
        } catch (Exception e) {
            messageErrorField.setText(
                Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
            );
            e.printStackTrace();
            return;
        }
        
        messageErrorField.setText("");
        
        if (!Main.appCtrl.startsValidation(Integer.parseInt(startsField.getText()))) {
            messageErrorField.setText(
                Main.english ? Main.bundleEn.getString("validation.rate") : Main.bundleEs.getString("validation.rate")
            );
            return;
        } else {
            messageErrorField.setText("");
        }
        
        Main.appCtrl.rateMovie(
            Main.appCtrl.getAuthController().getAuthService().getCurrentUser(),
            idField.getText(),
            Integer.parseInt(startsField.getText())
        );
        
        alert(
			Main.english ? Main.bundleEn.getString("rate.saved") : Main.bundleEs.getString("rate.saved"), 
			"info"
		);
        
        Scene scene = button1.getScene();
        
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
     * Navigates back to the main menu when the back button is clicked.
     *
     * @param event The ActionEvent triggered by the back button click.
     */
    @FXML 
    protected void back(ActionEvent event) {
        Scene scene = idField.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
