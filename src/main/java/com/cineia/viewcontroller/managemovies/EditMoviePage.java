package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import javafx.scene.text.*;
import javafx.scene.*;
import java.io.*;

import com.cineia.Main;
import com.cineia.controller.ValidationController;

/**
 * Controller for the movie editing view.
 * This class manages the user interface for editing movie details,
 * including input validation and navigation between views.
 */
public class EditMoviePage {

    @FXML
    private Button button1; // Button to confirm the editing of the movie

    @FXML
    private Button button2; // Button to go back to the previous view

    @FXML
    private Text title; // Title text for the edit movie page

    @FXML
    private Label movieIdLabel; // Label for the movie ID input field

    @FXML
    private Label titleLabel; // Label for the movie title input field

    @FXML
    private Label genreLabel; // Label for the movie genre input field

    @FXML
    private Label yearLabel; // Label for the movie year input field

    @FXML
    private Label directorLabel; // Label for the movie director input field

    @FXML
    private Label durationLabel; // Label for the movie duration input field

    @FXML
    private TextField idField; // Input field for the movie ID

    @FXML
    private TextField titleField; // Input field for the movie title

    @FXML
    private TextField genreField; // Input field for the movie genre

    @FXML
    private TextField yearField; // Input field for the movie year

    @FXML
    private TextField directorField; // Input field for the movie director

    @FXML
    private TextField durationField; // Input field for the movie duration

    @FXML
    private Label messageErrorField; // Label to display error messages
    
    private ValidationController validations = new ValidationController();

    /**
     * Initializes the view by setting the text for labels and buttons
     * based on the selected language (English or Spanish).
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.edit"));
            movieIdLabel.setText(Main.bundleEn.getString("movie.id"));
            titleLabel.setText(Main.bundleEn.getString("movie.title"));
            genreLabel.setText(Main.bundleEn.getString("movie.genre"));
            yearLabel.setText(Main.bundleEn.getString("movie.year"));
            directorLabel.setText(Main.bundleEn.getString("movie.director"));
            durationLabel.setText(Main.bundleEn.getString("movie.duration"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("movie.edit"));
            movieIdLabel.setText(Main.bundleEs.getString("movie.id"));
            titleLabel.setText(Main.bundleEs.getString("movie.title"));
            genreLabel.setText(Main.bundleEs.getString("movie.genre"));
            yearLabel.setText(Main.bundleEs.getString("movie.year"));
            directorLabel.setText(Main.bundleEs.getString("movie.director"));
            durationLabel.setText(Main.bundleEs.getString("movie.duration"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    /**
     * Handles the editing of a movie when the confirm button is clicked.
     * Validates the input fields and calls the editMovie method from the
     * application controller. Displays error messages for invalid inputs.
     *
     * @param event the action event triggered by clicking the confirm button
     */
    @FXML
    protected void editMovie(ActionEvent event) {
        String id = idField.getText();
        String title = titleField.getText();
        String genre = genreField.getText();
        String year = yearField.getText();
        String director = directorField.getText();
        String duration = durationField.getText();

        String[] inputs = {id, title, genre, year, director, duration};
        if (!(validations.areInputsValid(inputs))) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.allFields")
                    : Main.bundleEs.getString("error.allFields"));
            return;
        } else {
            messageErrorField.setText("");
        }

        try {
            Integer.parseInt(id);
        } catch (Exception e) {
            e.printStackTrace();
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidId") : Main.bundleEs.getString("error.invalidId"));
            return;
        }

        if (!(validations.isValidYear(year))) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidYear")
                    : Main.bundleEs.getString("error.invalidYear"));
			return;
        } else {
            messageErrorField.setText("");
        }

        if (!(validations.isValidDuration(duration))) {
            messageErrorField.setText(Main.english
                    ? Main.bundleEn.getString("error.invalidDuration")
                    : Main.bundleEs.getString("error.invalidDuration"));
            return;
        } else {
            messageErrorField.setText("");
        }

        Scene scene = button1.getScene();
        
        // Check if the movie was found and edited successfully
        messageErrorField.setText(Main.appCtrl.editMovie(
                id,
                title,
                genre,
                year,
                director,
                duration
        ));
        if (!messageErrorField.getText().isEmpty()) {
			alert(
				Main.english
                    ? Main.bundleEn.getString("settings.edit.failed")
                    : Main.bundleEs.getString("settings.edit.failed"),
				"error"
			);
			
			return;
		}
		
		alert(
				Main.english
                    ? Main.bundleEn.getString("settings.edit.success")
                    : Main.bundleEs.getString("settings.edit.success"),
				"info"
			);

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
     * Navigates back to the previous movie management page when the back button is clicked.
     *
     * @param event the action event triggered by clicking the back button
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
