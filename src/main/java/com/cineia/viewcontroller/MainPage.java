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

import java.net.URL;

/**
 * Controlador para la vista principal de la aplicación
 */
public class MainPage {

	//~ @FXML private Text actiontarget;
	@FXML private Button button1;
	
	@FXML protected void login(ActionEvent event){
		try {
			// Cargar la nueva página FXML
			URL fxmlUrl = getClass().getResource("/com/cineia/views/login.fxml");
			
			if (fxmlUrl == null) {
				System.err.println("No se pudo encontrar el archivo FXML");
				System.err.println("Buscando en: /com/cineia/views/login.fxml");
				throw new IOException("Archivo FXML no encontrado");
			}
			
			Parent loginPage = FXMLLoader.load(fxmlUrl);
			
			// Obtener la escena actual
			Scene now = button1.getScene();
			
			// Cambiar la escena
			now.setRoot(loginPage);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@FXML protected void register(ActionEvent event){
		try {
			// Cargar la nueva página FXML
			URL fxmlUrl = getClass().getResource("/com/cineia/views/register.fxml");
			
			if (fxmlUrl == null) {
				System.err.println("No se pudo encontrar el archivo FXML");
				System.err.println("Buscando en: /com/cineia/views/login.fxml");
				throw new IOException("Archivo FXML no encontrado");
			}
			
			Parent loginPage = FXMLLoader.load(fxmlUrl);
			
			// Obtener la escena actual
			Scene now = button1.getScene();
			
			// Cambiar la escena
			now.setRoot(loginPage);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@FXML protected void exit(ActionEvent event){
		System.exit(0); // Exit
	}
}




