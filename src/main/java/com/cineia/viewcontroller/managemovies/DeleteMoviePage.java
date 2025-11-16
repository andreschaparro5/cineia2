package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.text.*;
import javafx.scene.*;
import java.io.*;

import com.cineia.Main;

/**
 * The DeleteMoviePage class is responsible for managing the user interface 
 * for deleting a movie from the application. It provides functionality to 
 * input a movie ID, delete the corresponding movie, and navigate back to 
 * the previous menu.
 * 
 * This class uses JavaFX for the user interface and is linked to an FXML 
 * file for layout. It supports both English and Spanish languages based on 
 * the user's preference.
 */
public class DeleteMoviePage {

    @FXML
    private Button button1; // Button to confirm deletion of the movie

    @FXML
    private Button button2; // Button to navigate back to the previous menu

    @FXML
    private Text title; // Title text displayed on the page

    @FXML
    private Label movieIdLabel; // Label for the movie ID input field

    @FXML
    private TextField idField; // Input field for the movie ID

    @FXML
    private Label messageErrorField; // Label to display error messages

    /**
     * Initializes the DeleteMoviePage by setting the text for the title, 
     * movie ID label, and buttons based on the current language setting.
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.delete"));
            movieIdLabel.setText(Main.bundleEn.getString("movie.id"));
            button1.setText(Main.bundleEn.getString("movie.delete"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("movie.delete"));
            movieIdLabel.setText(Main.bundleEs.getString("movie.id"));
            button1.setText(Main.bundleEs.getString("movie.delete"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    /**
     * Deletes the movie with the ID provided in the input field. If the 
     * deletion is successful, it navigates back to the manage movies page. 
     * If the deletion fails, an error message is displayed.
     *
     * @param event The ActionEvent triggered by clicking the delete button.
     */
    @FXML
    protected void deleteMovie(ActionEvent event) {
        Scene scene = button1.getScene();

        if (!Main.appCtrl.deleteMovie(idField.getText())) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.deleteMovie")
                    : Main.bundleEs.getString("error.deleteMovie"));
            return;
        } else {
            messageErrorField.setText("");
            
            alert(
				Main.english
                    ? Main.bundleEn.getString("movie.deleted")
                    : Main.bundleEs.getString("movie.deleted"),
				"info"
			);
        }

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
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
     * Navigates back to the previous menu when the back button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the back button.
     */
    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
