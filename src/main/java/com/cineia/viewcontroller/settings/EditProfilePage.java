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

public class EditProfilePage {
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private TextField oldIdField;
	
	@FXML
	private TextField newIdField;
	
	@FXML
	private TextField nombreField;
	
	@FXML
	private TextField correoField;
	
	@FXML
	private PasswordField contrasenaField;
	
	@FXML protected void editProfile(ActionEvent event){
		Scene scene = button1.getScene();
		
		String[] data = {
			oldIdField.getText(),
			newIdField.getText(),
			nombreField.getText(),
			correoField.getText(),
			contrasenaField.getText()
		};
		
		Main.appCtrl.editarPerfil(
			Main.appCtrl.getAuthController().getAuthService().getUsuarioActual(),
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




