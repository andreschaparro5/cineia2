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
public class GetRecommendationsPage {
	@FXML
	private Label listRecommendations;
	
	@FXML
	private Button buton1;
	
	@FXML
	private Button button2;
	
	@FXML protected void show(ActionEvent event){
		listRecommendations.setText(
			Main.appCtrl.showRecommendations(
				Main.authCtrl.getAuthService().getCurrentUser() //Cambiar appCtrl.getAuthService() por authCtrl
															  // Esto es mejor debido a que authCtrl tiene todos los
															  //Datos actualizados del programa
		));
	}
	
	@FXML protected void back(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
}




