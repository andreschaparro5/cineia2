package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.*;

import java.io.*;
import java.net.URL;
import com.cineia.Main;

/**
 * Controller for the main page of the application.
 * It manages user interactions related to logging in, registering, changing the language,
 * and exiting the application.
 */
public class MainPage {
    
    @FXML
    private Button button1; // Button for login
    
    @FXML
    private Button button2; // Button for registration
    
    @FXML
    private Button button3;
    
    @FXML
    private Button button4; // Button for changing language
    
    @FXML
    private Button button5; // Button for exiting the application
    
    @FXML private Label aboutLabel;
    @FXML private Label aboutTextLabel;
    @FXML private Label socialLabel;
    
    /**
     * Initializes the main page by setting the button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            button1.setText(Main.bundleEn.getString("auth.login"));
            button2.setText(Main.bundleEn.getString("auth.register"));
            button3.setText(Main.bundleEn.getString("menu.reports"));
            button4.setText(Main.bundleEn.getString("menu.change"));
            button5.setText(Main.bundleEn.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            button1.setText(Main.bundleEs.getString("auth.login"));
            button2.setText(Main.bundleEs.getString("auth.register"));
            button3.setText(Main.bundleEs.getString("menu.reports"));
            button4.setText(Main.bundleEs.getString("menu.change"));
            button5.setText(Main.bundleEs.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }
    }
    
    /**
     * Toggles the language preference between English and Spanish
     * and updates the button texts accordingly.
     *
     * @param event The ActionEvent triggered by the change language button click.
     */
    @FXML 
    protected void change(ActionEvent event) {
        Main.english = !Main.english;
        
        if (Main.english) {
            button1.setText(Main.bundleEn.getString("auth.login"));
            button2.setText(Main.bundleEn.getString("auth.register"));
            button3.setText(Main.bundleEn.getString("menu.reports"));
            button4.setText(Main.bundleEn.getString("menu.change"));
            button5.setText(Main.bundleEn.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEn.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEn.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEn.getString("main.social"));
        } else {
            button1.setText(Main.bundleEs.getString("auth.login"));
            button2.setText(Main.bundleEs.getString("auth.register"));
            button3.setText(Main.bundleEs.getString("menu.reports"));
            button4.setText(Main.bundleEs.getString("menu.change"));
            button5.setText(Main.bundleEs.getString("menu.exit"));
            aboutLabel.setText(Main.bundleEs.getString("main.about"));
            aboutTextLabel.setText(Main.bundleEs.getString("main.aboutText"));
            socialLabel.setText(Main.bundleEs.getString("main.social"));
        }

    }
    
    /**
     * Navigates to the login page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the login button click.
     */
    @FXML 
    protected void login(ActionEvent event) {
        try {
            // Load the new FXML page
            URL fxmlUrl = getClass().getResource("/com/cineia/views/login.fxml");
            
            if (fxmlUrl == null) {
                throw new IOException("FXML file not found");
            }
            
            Parent loginPage = FXMLLoader.load(fxmlUrl);
            
            // Get the current scene
            Scene now = button1.getScene();
            
            // Change the scene
            now.setRoot(loginPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the registration page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the register button click.
     */
    @FXML 
    protected void register(ActionEvent event) {
        try {
            // Load the new FXML page
            URL fxmlUrl = getClass().getResource("/com/cineia/views/register.fxml");
            
            if (fxmlUrl == null) {
                throw new IOException("FXML file not found");
            }
            
            Parent registerPage = FXMLLoader.load(fxmlUrl);
            
            // Get the current scene
            Scene now = button1.getScene();
            
            // Change the scene
            now.setRoot(registerPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the reports page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the reports button click.
     */
    @FXML 
    protected void reports(ActionEvent event) {
        Scene scene = button3.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/reports.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Exits the application when the exit button is clicked.
     *
     * @param event The ActionEvent triggered by the exit button click.
     */
    @FXML 
    protected void exit(ActionEvent event) {
        System.exit(0); // Exit the application
    }
}
