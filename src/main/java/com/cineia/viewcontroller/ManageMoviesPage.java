package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the manage movies view of the application.
 * It manages user interactions related to adding, listing, editing, and deleting movies.
 */
public class ManageMoviesPage {
    
    @FXML
    private Text title;
    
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
    
    /**
     * Initializes the manage movies page by setting the title and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("menu.movies"));
            button1.setText(Main.bundleEn.getString("movie.add"));
            button2.setText(Main.bundleEn.getString("movie.list"));
            button3.setText(Main.bundleEn.getString("movie.edit"));
            button4.setText(Main.bundleEn.getString("movie.delete"));
            button5.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("menu.movies"));
            button1.setText(Main.bundleEs.getString("movie.add"));
            button2.setText(Main.bundleEs.getString("movie.list"));
            button3.setText(Main.bundleEs.getString("movie.edit"));
            button4.setText(Main.bundleEs.getString("movie.delete"));
            button5.setText(Main.bundleEs.getString("menu.back"));
        }
    }
    
    /**
     * Navigates to the add movie page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the add movie button click.
     */
    @FXML 
    protected void addMovie(ActionEvent event) {
        Scene scene = button1.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/add-movie.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the list movies page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the list movies button click.
     */
    @FXML 
    protected void listMovies(ActionEvent event) {
        Scene scene = button2.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/list-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the edit movie page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the edit movie button click.
     */
    @FXML 
    protected void editMovie(ActionEvent event) {
        Scene scene = button3.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/edit-movie.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the delete movie page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the delete movie button click.
     */
    @FXML 
    protected void deleteMovie(ActionEvent event) {
        Scene scene = button4.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/delete-movie.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates back to the main menu when the back button is clicked.
     *
     * @param event The ActionEvent triggered by the back button click.
     */
    @FXML 
    protected void back(ActionEvent event) {
        Scene scene = button5.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



