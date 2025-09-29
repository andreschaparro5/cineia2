package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the main view of the application that handles displaying reports.
 * It manages the user interface for viewing reports and navigating back to the main menu.
 */
public class ReportsPage {
    
    @FXML
    private Text title;
    
    @FXML
    private Label reports;
    
    @FXML
    private Button button1;
    
    @FXML
    private Button button2;
    
    /**
     * Initializes the reports page by setting the title and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("menu.reports"));
            button1.setText(Main.bundleEn.getString("menu.ok"));
            button2.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("menu.reports"));
            button1.setText(Main.bundleEs.getString("menu.ok"));
            button2.setText(Main.bundleEs.getString("menu.back"));
        }
    }
    
    /**
     * Displays the reports when the associated button is clicked.
     *
     * @param event The ActionEvent triggered by the button click.
     */
    @FXML 
    protected void show(ActionEvent event) {
        reports.setText(
            Main.appCtrl.getReports()
        );
    }
    
    /**
     * Navigates back to the main menu when the back button is clicked.
     *
     * @param event The ActionEvent triggered by the back button click.
     */
    @FXML 
    protected void back(ActionEvent event) {
        Scene scene = reports.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
