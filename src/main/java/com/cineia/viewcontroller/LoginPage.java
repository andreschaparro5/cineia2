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
public class LoginPage {
	
	@FXML
	private TextField idField;
	
	@FXML
	private PasswordField contrasenaField;

	@FXML
	private Label messageErrorField;
	
	private String id;
	private String password;
	
	@FXML protected void obtenerDatos(ActionEvent event){
		System.out.println("Todo hasta qui esta funcionando bien - LoginPage: 33 -");
		
		id = idField.getText();
		password = contrasenaField.getText();
		
		String[] credenciales = {id, password};
		
		String message = Main.authCtrl.iniciarSesion(credenciales);
		
		if(message == null){
			messageErrorField.setText("Id o Contraseña Invalidos"); //Se añadio label por si escribe credenciales invalidas
			return;
		}else{
			messageErrorField.setText("");
		}
		
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el menu en LoginPage, en: /com/cineia/views/menu.fxml");
		}
	}

	@FXML protected void back() {
		Scene scene = idField.getScene();

		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el menu en LoginPage, en: /com/cineia/views/main-view.fxml");
		}
	}

}




