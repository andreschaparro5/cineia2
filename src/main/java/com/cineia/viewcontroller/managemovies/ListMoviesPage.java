package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the movie list management view.
 * This class handles the user interface for displaying a list of movies,
 * including initialization of UI elements and navigation between views.
 */
public class ListMoviesPage {
    
    @FXML
    private Text title; // Title text for the movie list page

    @FXML
    private Label listMovies; // Label to display the list of movies

    @FXML
    private Button button1; // Button to confirm and proceed

    @FXML
    private Button button2; // Button to go back to the previous view

    /**
     * Initializes the view by setting the text for the title and buttons
     * based on the selected language (English or Spanish).
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.list"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("movie.list"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }

    /**
     * Displays the list of movies when the show button is clicked.
     * Retrieves the movie list from the application controller and sets it
     * to the listMovies label.
     *
     * @param event the action event triggered by clicking the show button
     */
    @FXML
    protected void show(ActionEvent event) {
        listMovies.setText(Main.appCtrl.getMovies());
    }

    /**
     * Navigates back to the previous management page when the back button is clicked.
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
