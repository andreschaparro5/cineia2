package com.cineia.viewcontroller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;
import javafx.beans.property.*;

import java.io.*;
import java.util.List;

import com.cineia.Main;
import com.cineia.model.Movie;
import com.cineia.model.User;

/**
 * Controller for the main view of the application that handles displaying reports.
 * It manages the user interface for viewing reports and navigating back to the main menu.
 */
public class ReportsPage {
    
    @FXML
    private Text title;

    @FXML
    private Label top10movies;

    @FXML
    private Label top5users;
    
    @FXML
    private Label statistics;
    
    @FXML
    private Button button1;

    @FXML
    private TableView<Movie> tableTopMovies;

     @FXML
    private TableView<User> tableTopUsers;

    @FXML
    private TableColumn<Movie, String> colIdMovie;

    @FXML
    private TableColumn<User, String> colIdUser;

    @FXML
    private TableColumn<User, String> colName;

    @FXML
    private TableColumn<User, String> colRatesCount;
    
    @FXML
    private TableColumn<Movie, String> colTitle;
    
    @FXML
    private TableColumn<Movie, String> colGenre;
    
    @FXML
    private TableColumn<Movie, String> colYear;
    
    @FXML
    private TableColumn<Movie, String> colStars;

    @FXML
    private ScrollPane scrollPane;

    private ObservableList<Movie> moviesList;
    private ObservableList<User> usersList;
    
    /**
     * Initializes the reports page by setting the title and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS); // Setup scrollpane

        // TOP 10 MOVIES MOST RATED
        tableTopMovies.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        colIdMovie.setText(Main.appCtrl.getKeyResourceBundle("movie.id"));
        colTitle.setText(Main.appCtrl.getKeyResourceBundle("movie.title"));
        colGenre.setText(Main.appCtrl.getKeyResourceBundle("movie.genre"));
        colYear.setText(Main.appCtrl.getKeyResourceBundle("movie.year"));
        colStars.setText(Main.appCtrl.getKeyResourceBundle("rate.stars"));
        top10movies.setText(Main.appCtrl.getKeyResourceBundle("report.topMovies"));

        if (Main.english) {
            title.setText(Main.bundleEn.getString("menu.reports"));
            button1.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("menu.reports"));
            button1.setText(Main.bundleEs.getString("menu.back"));
        }

        List<Movie> top5MostRatedMovies = Main.appCtrl.getTop10MostRatedMovies();
        top5MostRatedMovies.removeIf(movie -> movie == null); // Remove null indexes

        moviesList = FXCollections.observableArrayList(top5MostRatedMovies); // Add list to fxml

        colIdMovie.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));
        colTitle.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitle()));
        colGenre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getGenre()));
        colYear.setCellValueFactory(data -> new SimpleStringProperty( String.valueOf( data.getValue().getYear()) ));
        colStars.setCellValueFactory(data -> new SimpleStringProperty(
            String.valueOf( Main.appCtrl.getTop10AverageMovies().get(data.getValue().getId()) ))
        );

        tableTopMovies.setItems(moviesList);

        // TOP 5 USERS MOST ENABLE
        tableTopUsers.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        colIdUser.setText(Main.appCtrl.getKeyResourceBundle("user.id"));
        colName.setText(Main.appCtrl.getKeyResourceBundle("user.name"));
        colRatesCount.setText(Main.appCtrl.getKeyResourceBundle("rate.count"));
        top5users.setText(Main.appCtrl.getKeyResourceBundle("report.activeUsers"));

        List<User> top5MostActiveUsers = Main.appCtrl.getTop5MostActiveUsers();
        top5MostActiveUsers.removeIf(user -> user == null); // Remove null indexes

        usersList = FXCollections.observableArrayList(top5MostActiveUsers); // Add list to fxml

        colIdUser.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getId()));
        colName.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getName()));
        colRatesCount.setCellValueFactory(data -> new SimpleStringProperty(
            String.valueOf( Main.appCtrl.getRatesCountTopUsers().get(data.getValue().getId()) )
        ));

        tableTopUsers.setItems(usersList);

        statistics.setText(Main.appCtrl.getStatistics()); // Add overall statistics
    }
 
    
    /**
     * Navigates back to the main menu when the back button is clicked.
     *
     * @param event The ActionEvent triggered by the back button click.
     */
    @FXML 
    protected void back(ActionEvent event) {
        Scene scene = button1.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
