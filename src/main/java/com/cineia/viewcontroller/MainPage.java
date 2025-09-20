package com.cineia.viewcontroller;

import com.cineia.model.*;

import com.google.gson.*;
import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.text.*;
import javafx.scene.*;
import javafx.stage.*;

import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;

/**
 * Controlador para la vista principal de la aplicación
 */
public class MainPage {

    @FXML private Text actiontarget;
    
    @FXML protected void handleSubmitButtonAction(ActionEvent event){
		actiontarget.setText("Esta accediendo...");
	}
    
}
