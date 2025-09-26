package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;
import com.cineia.utils.Validations;

/**
 * Controlador para la vista de añadir películas
 */
public class AddMoviePage {

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Text title;

    @FXML
    private Label movieId;

    @FXML
    private Label titleLabel;

    @FXML
    private Label genreLabel;

    @FXML
    private Label yearLabel;

    @FXML
    private Label directorLabel;

    @FXML
    private Label durationLabel;

    @FXML
    private TextField idField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField genreField;

    @FXML
    private TextField yearField;

    @FXML
    private TextField directorField;

    @FXML
    private TextField durationField;

    @FXML
    private Label messageErrorField;

    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.title"));
            movieId.setText(Main.bundleEn.getString("movie.id"));
            titleLabel.setText(Main.bundleEn.getString("movie.title"));
            genreLabel.setText(Main.bundleEn.getString("movie.genre"));
            yearLabel.setText(Main.bundleEn.getString("movie.year"));
            directorLabel.setText(Main.bundleEn.getString("movie.director"));
            durationLabel.setText(Main.bundleEn.getString("movie.duration"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("movie.title"));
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

    @FXML
    protected void addMovie(ActionEvent event) {
        String id = idField.getText();
        String title = titleField.getText();
        String genre = genreField.getText();
        String year = yearField.getText();
        String director = directorField.getText();
        String duration = durationField.getText();

        String[] entradas = { id, title, genre, year, director, duration };

        if (!(Validations.areInputsValid(entradas))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.allFields") : Main.bundleEs.getString("error.allFields"));
            return;
        } else {
            messageErrorField.setText("");
        }
		
		try{
			Integer.parseInt(id);
		}catch(Exception e){
			e.printStackTrace();
			 messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidId") : Main.bundleEs.getString("error.invalidId"));
			return;
		}
		
		if (!(Validations.isValidYear(year))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidYear") : Main.bundleEs.getString("error.invalidYear"));
            return;
        } else {
            messageErrorField.setText("");
        }

        if (!(Validations.isValidYear(year))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidYear") : Main.bundleEs.getString("error.invalidYear"));
            return;
        } else {
            messageErrorField.setText("");
        }

        if (!(Validations.isValidDuration(duration))) {
            messageErrorField.setText(Main.english ? Main.bundleEn.getString("error.invalidDuration") : Main.bundleEs.getString("error.invalidDuration"));
            return;
        } else {
            messageErrorField.setText("");
        }

        messageErrorField.setText("");

        Main.appCtrl.addMovie(
                id,
                title,
                genre,
                Integer.parseInt(year),
                director,
                Double.parseDouble(duration));

        Scene scene = button1.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
