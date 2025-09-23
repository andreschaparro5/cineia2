package com.cineia.viewcontroller.managemovies;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;
import java.io.*;

import com.cineia.Main;

/**
 * Controlador para la vista de eliminar películas
 */
public class DeleteMoviePage {

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Text title;

    @FXML
    private Label movieIdLabel;

    @FXML
    private TextField idField;

    @FXML
    private Label messageErrorField;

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
        }

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();

        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
