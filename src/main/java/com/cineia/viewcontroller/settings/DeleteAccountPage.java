package com.cineia.viewcontroller.settings;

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

public class DeleteAccountPage {
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private TextField idField;
	
	@FXML
	private PasswordField contrasenaField;
	
	@FXML
	private Label messageErrorField;

	@FXML protected void deleteAccount(ActionEvent event){
		Scene scene = button1.getScene();
		
		try{
			Integer.parseInt(idField.getText());
		}catch(Exception e){
			messageErrorField.setText("El id debe ser un número");
			return;
		}
		
		if(contrasenaField.getText().isEmpty()){
			messageErrorField.setText("La contraseña no puede estar vacia");
			return;
		}
		
		String[] data = {
			idField.getText(),
			contrasenaField.getText()
		};
		
		Main.authCtrl.deleteAccount(
			data
		);
		
		try{
			Parent appPage = FXMLLoader.load(
				getClass().getResource("/com/cineia/views/settings.fxml")
			);
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	@FXML protected void back(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/settings.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}




