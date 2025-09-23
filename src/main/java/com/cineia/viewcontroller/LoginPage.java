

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
	private Text title;
	
	@FXML
	private TextField idField;
	
	@FXML
	private Label passwordLabel;
	
	@FXML
	private PasswordField contrasenaField;

	@FXML
	private Label messageErrorField;
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	private String id;
	private String password;
	
	@FXML private void initialize(){
		if(Main.english){
			title.setText(Main.bundleEn.getString("auth.login"));
			passwordLabel.setText(Main.bundleEn.getString("auth.password"));
			button1.setText(Main.bundleEn.getString("auth.login"));
			button2.setText(Main.bundleEn.getString("menu.back"));
		}else{
			title.setText(Main.bundleEs.getString("auth.login"));
			passwordLabel.setText(Main.bundleEs.getString("auth.password"));
			button1.setText(Main.bundleEs.getString("auth.login"));
			button2.setText(Main.bundleEs.getString("menu.back"));
		}
	}
	
	@FXML protected void obtenerDatos(ActionEvent event){
		
		id = idField.getText();
		password = contrasenaField.getText();
		
		String[] credenciales = {id, password};
		
		String message = Main.authCtrl.login(credenciales);
		
		if(message == null){
			messageErrorField.setText(
				Main.english ? Main.bundleEn.getString("validation.id") : Main.bundleEs.getString("validation.id")
			);
			return;
		}else{
			messageErrorField.setText("");
		}
		
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}

	@FXML protected void back() {
		Scene scene = idField.getScene();

		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}

}




