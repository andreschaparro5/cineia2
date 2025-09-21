package com.cineia.viewcontroller;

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

import com.cineia.Main;

/**
 * Controlador para la vista principal de la aplicación
 */
public class RateMoviePage {
	
	@FXML
	private TextField idField;
	
	@FXML protected void obtenerDatos(ActionEvent event){
		System.out.println("Oka oka oka");
	}
	@FXML protected void back(ActionEvent event){
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el menu en RateMovie, en: /com/cineia/views/menu.fxml");
		}
	}

}




