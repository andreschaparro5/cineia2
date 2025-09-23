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
public class MenuPage {
	
	@FXML
	private Button button1;
	@FXML
	private Button button2;
	@FXML
	private Button button3;
	@FXML
	private Button button4;
	@FXML
	private Button button5;
	@FXML
	private Button button6;
	
	@FXML
	private Label currentUser;
	
	@FXML private void initialize(){
		if(Main.english){
			currentUser.setText(Main.bundleEn.getString("user")+Main.authService.getCurrentUser().getName());
			button1.setText(Main.bundleEn.getString("menu.movies"));
			button2.setText(Main.bundleEn.getString("menu.rate"));
			button3.setText(Main.bundleEn.getString("menu.reports"));
			button4.setText(Main.bundleEn.getString("menu.recommend"));
			button5.setText(Main.bundleEn.getString("menu.settings"));
			button6.setText(Main.bundleEn.getString("menu.logout"));
		}else{
			currentUser.setText(Main.bundleEs.getString("user")+Main.authService.getCurrentUser().getName());
			button1.setText(Main.bundleEs.getString("menu.movies"));
			button2.setText(Main.bundleEs.getString("menu.rate"));
			button3.setText(Main.bundleEs.getString("menu.reports"));
			button4.setText(Main.bundleEs.getString("menu.recommend"));
			button5.setText(Main.bundleEs.getString("menu.settings"));
			button6.setText(Main.bundleEs.getString("menu.logout"));
		}
	}
	
	@FXML protected void manageMovies(ActionEvent event){
		Scene scene = button1.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el manageMoviesen MenuPage, en: /com/cineia/views/manage-movies.fxml");
		}
	}
	
	@FXML protected void rateMovie(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/rate-movie.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el rateMovie en MenuPage, en: /com/cineia/views/rate-movie.fxml");
		}
	}
	@FXML protected void reports(ActionEvent event){
		Scene scene = button3.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/reports.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el reports en MenuPage, en: /com/cineia/views/reports.fxml");
		}
	}
	@FXML protected void getRecommendations(ActionEvent event){
		Scene scene = button4.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/get-recommendations.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el getRecommendations en MenuPage, en: /com/cineia/views/get-recommendations.fxml");
		}
	}
	@FXML protected void settings(ActionEvent event){
		Scene scene = button5.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/settings.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el settings en MenuPage, en: /com/cineia/views/settings.fxml");
		}
	}
	@FXML protected void logout(ActionEvent event){
		Scene scene = button6.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/main-view.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println("No se pudo leer el main-view en MenuPage, en: /com/cineia/views/main-view.fxml");
		}
	}
}




