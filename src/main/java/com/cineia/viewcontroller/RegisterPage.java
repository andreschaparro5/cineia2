package com.cineia.viewcontroller;

import javafx.event.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.*;

import com.cineia.utils.Validations;
import java.io.*;

import com.cineia.Main;

/**
 * Controlador para la vista del registro de la aplicación
 */
public class RegisterPage {
	
	@FXML
	private TextField idField;
	
	@FXML
	private Label messageErrorIdField;
	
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
	
	@FXML private Label title;
	
	@FXML private Label nameLabel;
	
	@FXML private Label emailLabel;
	
	@FXML private Label passwordLabel;
	
	@FXML private Button button1;
	@FXML private Button button2;
	
	private String id;
	private String nombre;
	private String correo;
	private String password;
	
	@FXML private void initialize(){
		if(Main.english){
			title.setText(Main.bundleEn.getString("auth.register"));
			nameLabel.setText(Main.bundleEn.getString("user.name"));
			emailLabel.setText(Main.bundleEn.getString("user.email"));
			passwordLabel.setText(Main.bundleEn.getString("auth.password"));
			button1.setText(Main.bundleEn.getString("auth.register"));
			button2.setText(Main.bundleEn.getString("menu.back"));
		}else{
			title.setText(Main.bundleEs.getString("auth.register"));
			nameLabel.setText(Main.bundleEs.getString("user.name"));
			emailLabel.setText(Main.bundleEs.getString("user.email"));
			passwordLabel.setText(Main.bundleEs.getString("auth.password"));
			button1.setText(Main.bundleEs.getString("auth.register"));
			button2.setText(Main.bundleEs.getString("menu.back"));
		}
	}
	
	@FXML protected void obtenerDatos(ActionEvent event){
		if((idField.getText().isEmpty()) &&
			(nombreField.getText().isEmpty()) &&
			(correoField.getText().isEmpty()) &&
			(contrasenaField.getText().isEmpty())
		){
			messageErrorContrasenaField.setText(
				Main.english ? Main.bundleEn.getString("error.allFields") : Main.bundleEs.getString("error.allFields")
			);
			return;
		}else{
			messageErrorContrasenaField.setText("");
		}
		
		try{
			Integer.parseInt(idField.getText());
		}catch(Exception e){
			messageErrorIdField.setText(
				Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
			);
			return;
		}
		
		messageErrorIdField.setText("");
		
		if(nombreField.getText().isEmpty()){
			messageErrorNombreField.setText(
				Main.english ? Main.bundleEn.getString("validation.empty.name") : Main.bundleEs.getString("validation.empty.name")
			);
			return;
		}else{
			messageErrorNombreField.setText("");
		}
		
		if(correoField.getText().isEmpty()){
			messageErrorCorreoField.setText(
				Main.english ? Main.bundleEn.getString("validation.empty.email") : Main.bundleEs.getString("validation.empty.email")
			);
			return;
		}else
		{
			messageErrorCorreoField.setText("");
		}
		if(contrasenaField.getText().isEmpty()){
			messageErrorContrasenaField.setText(
				Main.english ? Main.bundleEn.getString("validation.empty.password") : Main.bundleEs.getString("validation.empty.password")
			);
			return;
		}else{
			messageErrorContrasenaField.setText("");
		}
		
		if(!Validations.isValidEmail(correoField.getText())){
			messageErrorCorreoField.setText(
				Main.english ? Main.bundleEn.getString("error.invalidEmail") : Main.bundleEs.getString("error.invalidEmail")
			);
			return;
		}else{
			messageErrorCorreoField.setText("");
		}
		
		id = idField.getText();
		nombre = nombreField.getText();
		correo = correoField.getText();
		password = contrasenaField.getText();
		
		String[] data = {id, nombre, correo, password};
		
		Main.authCtrl.registerUser(data);
		
		Scene scene = idField.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			e.printStackTrace();
		}
	}

	@FXML protected void back() {
		Scene scene = idField.getScene();

		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			e.printStackTrace();
		}
	}
}




