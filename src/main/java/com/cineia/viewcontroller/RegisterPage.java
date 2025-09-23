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
public class RegisterPage {
	
	@FXML
	private TextField idField;
	
	@FXML
	private TextField nombreField;
	
	@FXML
	private TextField correoField;
	
	@FXML
	private PasswordField contrasenaField;
	
	private String id;
	private String nombre;
	private String correo;
	private String password;
	
	@FXML protected void obtenerDatos(ActionEvent event){
		id = idField.getText();
		nombre = nombreField.getText();
		correo = correoField.getText();
		password = contrasenaField.getText();
		
		String[] data = {id, nombre, correo, password};
		
		System.out.println(Main.authCtrl.registerUser(data) ? "Registro satisfactorio" : "Fallo en su registro");
		
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el main-view en RegisterPage, en: /com/cineia/views/main-view.fxml");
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




