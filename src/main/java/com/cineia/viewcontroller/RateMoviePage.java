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
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private TextField idField;
	
	@FXML
	private TextField startsField;
	
	@FXML
	private Label messageErrorField;
	
	@FXML protected void obtenerDatos(ActionEvent event){
		try{
			Integer.parseInt(idField.getText());
		}catch(Exception e){
			messageErrorField.setText("Escriba un número");
			System.out.println(e.getMessage());
			return;
		}
		
		try{
			Integer.parseInt(startsField.getText());
		}catch(Exception e){
			messageErrorField.setText("Escriba un número");
			System.out.println(e.getMessage());
			return;
		}
		
		if(!Main.appCtrl.startsValidation(Integer.parseInt(startsField.getText()))){
			messageErrorField.setText("Califique de 1 a 5");
			return;
		}
		Main.appCtrl.rateMovie(
			Main.appCtrl.getAuthController().getAuthService().getCurrentUser(),
			idField.getText(),
			Integer.parseInt(startsField.getText())
		);
		
		Scene scene = button1.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
	@FXML protected void back(ActionEvent event){
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}

}




