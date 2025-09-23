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
import com.cineia.utils.Validations;

public class EditProfilePage {
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private TextField oldIdField;
	
	@FXML
	private Label messageErrorOldIdField;
	
	@FXML
	private TextField newIdField;
	
	@FXML
	private Label messageErrorNewIdField;
	
	@FXML
	private TextField nombreField;
	
	@FXML
	private Label messageErrorNombreField;
	
	@FXML
	private TextField correoField;
	
	@FXML
	private Label messageErrorCorreoField;
	
	@FXML
	private PasswordField contrasenaField;
	
	@FXML
	private Label messageErrorContrasenaField;
	
	@FXML
	private Label messageErrorField;
	
	@FXML protected void editProfile(ActionEvent event){
		Scene scene = button1.getScene();
		
		if((oldIdField.getText().isEmpty()) &&
			(newIdField.getText().isEmpty()) &&
			(nombreField.getText().isEmpty()) &&
			(correoField.getText().isEmpty()) &&
			(contrasenaField.getText().isEmpty())
		){
			messageErrorField.setText("Ningun campo puede estar vació");
			return;
		}
		
		try{
			Integer.parseInt(oldIdField.getText());
		}catch(Exception e){
			messageErrorOldIdField.setText("El id debe ser un número");
			System.out.println(e.getMessage());
			return;
		}
		
		try{
			Integer.parseInt(newIdField.getText());
		}catch(Exception e){
			messageErrorNewIdField.setText("El id debe ser un número");
			System.out.println(e.getMessage());
			return;
		}
		
		if(nombreField.getText().isEmpty()){
			messageErrorNombreField.setText("El nombre no puede estar vacio");
			return;
		}
		
		if(!Validations.isValidEmail(correoField.getText())){
			messageErrorCorreoField.setText("El correo no esta bien escrito");
			return;
		}
		
		if(contrasenaField.getText().isEmpty()){
			messageErrorNombreField.setText("La contraseña no puede estar vacia");
			return;
		}
		
		messageErrorOldIdField.setText("");
		messageErrorNewIdField.setText("");
		messageErrorNombreField.setText("");
		messageErrorCorreoField.setText("");
		messageErrorContrasenaField.setText("");
		
		String[] data = {
			oldIdField.getText(),
			newIdField.getText(),
			nombreField.getText(),
			correoField.getText(),
			contrasenaField.getText()
		};
		
		Main.appCtrl.editProfile(
			Main.appCtrl.getAuthController().getAuthService().getCurrentUser(),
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




