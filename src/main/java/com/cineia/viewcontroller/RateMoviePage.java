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
	private Text title;
	
	@FXML
	private Label movieIdLabel;
	
	@FXML
	private Label startsLabel;
	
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
	
	@FXML private void initialize(){
		if(Main.english){
			title.setText(Main.bundleEn.getString("menu.rate"));
			movieIdLabel.setText(Main.bundleEn.getString("movie.id"));
			startsLabel.setText(Main.bundleEn.getString("rate.stars"));
			button1.setText(Main.bundleEn.getString("menu.ok"));
			button2.setText(Main.bundleEn.getString("menu.back"));
		}else{
			title.setText(Main.bundleEs.getString("menu.rate"));
			movieIdLabel.setText(Main.bundleEs.getString("movie.id"));
			startsLabel.setText(Main.bundleEs.getString("rate.stars"));
			button1.setText(Main.bundleEs.getString("menu.ok"));
			button2.setText(Main.bundleEs.getString("menu.back"));
		}
	}
	
	@FXML protected void obtenerDatos(ActionEvent event){
		try{
			Integer.parseInt(idField.getText());
		}catch(Exception e){
			messageErrorField.setText(
				Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
			);
			System.out.println(e.getMessage());
			return;
		}
		
		messageErrorField.setText("");
		
		try{
			Integer.parseInt(startsField.getText());
		}catch(Exception e){
			messageErrorField.setText(
				Main.english ? Main.bundleEn.getString("validation.number") : Main.bundleEs.getString("validation.number")
			);
			System.out.println(e.getMessage());
			return;
		}
		
		messageErrorField.setText("");
		
		if(!Main.appCtrl.startsValidation(Integer.parseInt(startsField.getText()))){
			messageErrorField.setText(
				Main.english ? Main.bundleEn.getString("validation.rate") : Main.bundleEs.getString("validation.rate")
			);
			return;
		}else{
			messageErrorField.setText("");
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




