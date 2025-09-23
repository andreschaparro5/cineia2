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
public class SettingsPage {
	@FXML
	private Text title;
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private Button button3;
	
	@FXML private void initialize(){
		if(Main.english){
			title.setText(Main.bundleEn.getString("menu.settings"));
			button1.setText(Main.bundleEn.getString("settings.edit.profile"));
			button2.setText(Main.bundleEn.getString("settings.delete.account"));
			button3.setText(Main.bundleEn.getString("menu.back"));
		}else{
			title.setText(Main.bundleEs.getString("menu.settings"));
			button1.setText(Main.bundleEs.getString("settings.edit.profile"));
			button2.setText(Main.bundleEs.getString("settings.delete.account"));
			button3.setText(Main.bundleEs.getString("menu.back"));
		}
	}
	
	@FXML protected void editProfile(ActionEvent event){
		Scene scene = button1.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(
				getClass().getResource("/com/cineia/views/settings/edit-profile.fxml")
			);
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	@FXML protected void deleteAccount(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(
				getClass().getResource("/com/cineia/views/settings/delete-account.fxml")
			);
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	@FXML protected void back(ActionEvent event){
		Scene scene = button3.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}




