package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.*;

import java.io.*;

import com.cineia.Main;

/**
 * Controller for the main view of the application that handles user interactions
 * related to displaying recommendations and navigating back to the main menu.
 */
public class GetRecommendationsPage {
    
    @FXML
    private Label listRecommendations;
    
    @FXML
    private Button button1;
    
    @FXML
    private Button button2;
    
    /**
     * Displays the recommendations for the current user when the associated button is clicked.
     *
     * @param event The ActionEvent triggered by the button click.
     */
    @FXML 
    protected void show(ActionEvent event) {
        listRecommendations.setText(
            Main.appCtrl.showRecommendations(
                Main.authCtrl.getAuthService().getCurrentUser() // Change appCtrl.getAuthService() to authCtrl
                                                                // This is better because authCtrl has all the
                                                                // updated data of the program
        ));
    }
    
    /**
     * Navigates back to the main menu when the associated button is clicked.
     *
     * @param event The ActionEvent triggered by the button click.
     */
    @FXML 
    protected void back(ActionEvent event) {
        Scene scene = button2.getScene();
        
        try {
            Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
            scene.setRoot(appPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
