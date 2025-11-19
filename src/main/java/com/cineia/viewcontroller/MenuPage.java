package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the menu view of the application.
 * It manages user interactions related to navigating to different sections of the application,
 * including managing movies, rating movies, viewing reports, getting recommendations, 
 * accessing settings, and logging out.
 */
public class MenuPage {
    
    @FXML
    private Button button1;
    
    @FXML
    private Button button2;
    
    @FXML
    private Button button3;
    
    @FXML
    private Button button4;
    
    @FXML
    private Button button5;
    
    @FXML
    private Button button6;
    
    @FXML
    private Button button7;
    
    @FXML
    private Label currentUser;

    
    /**
     * Initializes the menu page by setting the current user label and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {

        if (Main.english) {
            currentUser.setText(Main.bundleEn.getString("user") + Main.authService.getCurrentUser().getName());
            button1.setText(Main.bundleEn.getString("menu.movies"));
            button2.setText(Main.bundleEn.getString("menu.rate"));
            button3.setText(Main.bundleEn.getString("menu.recommend"));
            button4.setText(Main.bundleEn.getString("menu.settings"));
            button5.setText(Main.bundleEn.getString("export"));
            button6.setText(Main.bundleEn.getString("menu.change"));
            button7.setText(Main.bundleEn.getString("menu.logout"));
        } else {
            currentUser.setText(Main.bundleEs.getString("user") + Main.authService.getCurrentUser().getName());
            button1.setText(Main.bundleEs.getString("menu.movies"));
            button2.setText(Main.bundleEs.getString("menu.rate"));
            button3.setText(Main.bundleEs.getString("menu.recommend"));
            button4.setText(Main.bundleEs.getString("menu.settings"));
            button5.setText(Main.bundleEs.getString("export"));
            button6.setText(Main.bundleEs.getString("menu.change"));
            button7.setText(Main.bundleEs.getString("menu.logout"));
        }
    }
    
    
    /**
     * Change the language (English or Spanish).
     */
    @FXML 
    protected void change(ActionEvent event) {
        Main.english = !Main.english;
        
        if (Main.english) {
            currentUser.setText(Main.bundleEn.getString("user") + Main.authService.getCurrentUser().getName());
            button1.setText(Main.bundleEn.getString("menu.movies"));
            button2.setText(Main.bundleEn.getString("menu.rate"));
            button3.setText(Main.bundleEn.getString("menu.recommend"));
            button4.setText(Main.bundleEn.getString("menu.settings"));
            button5.setText(Main.bundleEn.getString("export"));
            button6.setText(Main.bundleEn.getString("menu.change"));
            button7.setText(Main.bundleEn.getString("menu.logout"));
        } else {
            currentUser.setText(Main.bundleEs.getString("user") + Main.authService.getCurrentUser().getName());
            button1.setText(Main.bundleEs.getString("menu.movies"));
            button2.setText(Main.bundleEs.getString("menu.rate"));
            button3.setText(Main.bundleEs.getString("menu.recommend"));
            button4.setText(Main.bundleEs.getString("menu.settings"));
            button5.setText(Main.bundleEs.getString("export"));
            button6.setText(Main.bundleEs.getString("menu.change"));
            button7.setText(Main.bundleEs.getString("menu.logout"));
        }
    }
    
    /**
     * Export all data as csv and xml
     *
     * @param event The ActionEvent triggered by the rate movie button click.
     */
    @FXML 
    protected void export(ActionEvent event) {
        if(Main.appCtrl.exportAllToCSVAndXML()){
			alert(
				Main.english ? Main.bundleEn.getString("export.success") : Main.bundleEs.getString("export.success"),
				"info"
			);
		}else{
			alert(
				Main.english ? Main.bundleEn.getString("export.error") : Main.bundleEs.getString("export.error"),
				"error"
			);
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
     * Navigates to the manage movies page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the manage movies button click.
     */
    @FXML 
    protected void manageMovies(ActionEvent event) {
        Scene scene = button1.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the rate movie page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the rate movie button click.
     */
    @FXML 
    protected void rateMovie(ActionEvent event) {
        Scene scene = button2.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/rate-movie.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
    
    /**
     * Navigates to the get recommendations page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the get recommendations button click.
     */
    @FXML 
    protected void getRecommendations(ActionEvent event) {
        Scene scene = button4.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/get-recommendations.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the settings page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the settings button click.
     */
    @FXML 
    protected void settings(ActionEvent event) {
        Scene scene = button5.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/settings.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
			e.printStackTrace();
        }
    }
    
    /**
     * Logs out the current user and navigates back to the main view when the logout button is clicked.
     *
     * @param event The ActionEvent triggered by the logout button click.
     */
    @FXML 
    protected void logout(ActionEvent event) {
        Scene scene = button6.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



