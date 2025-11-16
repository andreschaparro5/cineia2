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
 * The AddMoviePage class is responsible for managing the user interface 
 * for adding a new movie to the application. It allows users to input 
 * various details about the movie, such as ID, title, genre, year, 
 * director, and duration. The class also validates the input fields 
 * before adding the movie to the system.
 * 
 * This class uses JavaFX for the user interface and is linked to an FXML 
 * file for layout. It supports both English and Spanish languages based on 
 * the user's preference.
 */
public class AddMoviePage {

    @FXML
    private Button button1; // Button to confirm adding the movie

    @FXML
    private Button button2; // Button to navigate back to the previous menu

    @FXML
    private Text title; // Title text displayed on the page

    @FXML
    private Label movieId; // Label for the movie ID input field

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
     * Initializes the AddMoviePage by setting the text for the title, 
     * labels, and buttons based on the current language setting.
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.add"));
            movieId.setText(Main.bundleEn.getString("movie.id"));
            titleLabel.setText(Main.bundleEn.getString("movie.title"));
            genreLabel.setText(Main.bundleEn.getString("movie.genre"));
            yearLabel.setText(Main.bundleEn.getString("movie.year"));
            directorLabel.setText(Main.bundleEn.getString("movie.director"));
            durationLabel.setText(Main.bundleEn.getString("movie.duration"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("movie.add"));
            movieId.setText(Main.bundleEs.getString("movie.id"));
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
     * Adds a new movie with the details provided in the input fields. 
     * Validates the input fields to ensure all required information is 
     * present and correctly formatted. If validation fails, an error 
     * message is displayed. If successful, the movie is added to the 
     * application and the user is navigated back to the manage movies page.
     *
     * @param event The ActionEvent triggered by clicking the add movie button.
     */
    @FXML
    protected void addMovie(ActionEvent event) {
        String id = idField.getText();
        String title = titleField.getText();
        String genre = genreField.getText();
        String year = yearField.getText();
        String director = directorField.getText();
        String duration = durationField.getText();

        String[] entradas = { id, title, genre, year, director, duration };

        if (!(validations.areInputsValid(entradas))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.allFields") : Main.bundleEs.getString("error.allFields"));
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
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidYear") : Main.bundleEs.getString("error.invalidYear"));
            return;
        } else {
            messageErrorField.setText("");
        }

        if (!(validations.isValidDuration(duration))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidDuration") : Main.bundleEs.getString("error.invalidDuration"));
            return;
        } else {
            messageErrorField.setText("");
        }

        messageErrorField.setText("");

        boolean value = Main.appCtrl.addMovie(
                id,
                title,
                genre,
                Integer.parseInt(year),
                director,
                Double.parseDouble(duration));
			
		if(value){
			alert(
				Main.english ? Main.bundleEn.getString("movie.added") : Main.bundleEs.getString("movie.added"), 
				"info"
			);
		}else{
			alert(
				Main.english ? Main.bundleEn.getString("error") : Main.bundleEs.getString("error"), 
				"error"
			);
		}
		
		
        Scene scene = button1.getScene();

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
