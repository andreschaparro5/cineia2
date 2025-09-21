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

/**
 * Controlador para la vista principal de la aplicación
 */
public class LoginPage {
	
	@FXML
	private TextField usuarioField;
	
	@FXML
	private PasswordField contrasenaField;
	
	private String id;
	private String password;
	
	@FXML protected void obtenerDatos(ActionEvent event){
		id = usuarioField.getText();
		password = contrasenaField.getText();
	}
	
	public String[] obtenerCredencialesLogin(){
		return new String[]{id, password};
	}
}




