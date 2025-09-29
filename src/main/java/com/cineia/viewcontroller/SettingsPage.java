package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the settings view of the application.
 * It manages user interactions related to editing the profile, deleting the account, and navigating back to the main menu.
 */
public class SettingsPage {
    
    @FXML
    private Text title;
    
    @FXML
    private Button button1;
    
    @FXML
    private Button button2;
    
    @FXML
    private Button button3;
    
    /**
     * Initializes the settings page by setting the title and button texts
     * based on the current language preference (English or Spanish).
     */
    @FXML 
    private void initialize() {
        if (Main.english) {
            title.setText(Main.bundleEn.getString("menu.settings"));
            button1.setText(Main.bundleEn.getString("settings.edit.profile"));
            button2.setText(Main.bundleEn.getString("settings.delete.account"));
            button3.setText(Main.bundleEn.getString("menu.back"));
        } else {
            title.setText(Main.bundleEs.getString("menu.settings"));
            button1.setText(Main.bundleEs.getString("settings.edit.profile"));
            button2.setText(Main.bundleEs.getString("settings.delete.account"));
            button3.setText(Main.bundleEs.getString("menu.back"));
        }
    }
    
    /**
     * Navigates to the edit profile page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the edit profile button click.
     */
    @FXML 
    protected void editProfile(ActionEvent event) {
        Scene scene = button1.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(
                getClass().getResource("/com/cineia/views/settings/edit-profile.fxml")
            );
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Navigates to the delete account page when the corresponding button is clicked.
     *
     * @param event The ActionEvent triggered by the delete account button click.
     */
    @FXML 
    protected void deleteAccount(ActionEvent event) {
        Scene scene = button2.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(
                getClass().getResource("/com/cineia/views/settings/delete-account.fxml")
            );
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
        Scene scene = button3.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
