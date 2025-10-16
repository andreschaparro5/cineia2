package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.ArrayList;
import com.cineia.model.Movie;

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
    private Button button1; // Button to go back to the previous view
    
    //~ @FXML private Text colId;
    //~ @FXML private Text colTitle;
    //~ @FXML private Text colGenre;
    //~ @FXML private Text colYear;
    //~ @FXML private Text colDirector;
    //~ @FXML private Text colDuration;
    
    @FXML private TableView<Movie> table;
    @FXML private TableColumn<Movie, String> colId;
    @FXML private TableColumn<Movie, String> colTitle;
    @FXML private TableColumn<Movie, String> colGenre;
    @FXML private TableColumn<Movie, Integer> colYear;
    @FXML private TableColumn<Movie, String> colDirector;
    @FXML private TableColumn<Movie, Double> colDuration;
    
    
    
    private ObservableList<Movie> data;

    /**
     * Initializes the view by setting the text for the title and buttons
     * based on the selected language (English or Spanish).
     */
    @FXML
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("movie.list"));
            button1.setText(Main.bundleEn.getString("menu.back"));
            colId.setText(Main.bundleEn.getString("movie.id"));
            colTitle.setText(Main.bundleEn.getString("movie.title"));
            colGenre.setText(Main.bundleEn.getString("movie.genre"));
            colYear.setText(Main.bundleEn.getString("movie.year"));
            colDirector.setText(Main.bundleEn.getString("movie.director"));
            colDuration.setText(Main.bundleEn.getString("movie.duration"));
        } else {
            title.setText(Main.bundleEs.getString("movie.list"));
            button1.setText(Main.bundleEs.getString("menu.back"));
            colId.setText(Main.bundleEs.getString("movie.id"));
            colTitle.setText(Main.bundleEs.getString("movie.title"));
            colGenre.setText(Main.bundleEs.getString("movie.genre"));
            colYear.setText(Main.bundleEs.getString("movie.year"));
            colDirector.setText(Main.bundleEs.getString("movie.director"));
            colDuration.setText(Main.bundleEs.getString("movie.duration"));
        }
        
		colId.setCellValueFactory(new PropertyValueFactory<>("id"));
		colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
		colGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
		colYear.setCellValueFactory(new PropertyValueFactory<>("year"));
		colDirector.setCellValueFactory(new PropertyValueFactory<>("director"));
		colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        
        data = FXCollections.observableArrayList(
			Main.appCtrl.getAllMovies()
        );
        
        table.setItems(data);
        
        //~ ArrayList<Movie> movies = new ArrayList<>(); 
        
        //~ movies = Main.appCtrl.getAllMovies();
        
        //~ listMovies.setText(Main.appCtrl.getMovies());
    }

    /**
     * Navigates back to the previous management page when the back button is clicked.
     *
     * @param event the action event triggered by clicking the back button
     */
    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button1.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
