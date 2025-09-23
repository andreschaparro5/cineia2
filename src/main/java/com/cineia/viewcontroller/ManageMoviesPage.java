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
public class ManageMoviesPage {
	@FXML
	private Text title;
	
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
	
	@FXML private void initialize(){
		if(Main.english){
			title.setText(Main.bundleEn.getString("menu.movies"));
			button1.setText(Main.bundleEn.getString("movie.add"));
			button2.setText(Main.bundleEn.getString("movie.list"));
			button3.setText(Main.bundleEn.getString("movie.edit"));
			button4.setText(Main.bundleEn.getString("movie.delete"));
			button5.setText(Main.bundleEn.getString("menu.back"));
		}else{
			title.setText(Main.bundleEs.getString("menu.movies"));
			button1.setText(Main.bundleEs.getString("movie.add"));
			button2.setText(Main.bundleEs.getString("movie.list"));
			button3.setText(Main.bundleEs.getString("movie.edit"));
			button4.setText(Main.bundleEs.getString("movie.delete"));
			button5.setText(Main.bundleEs.getString("menu.back"));
		}
	}
	
	@FXML protected void addMovie(ActionEvent event){
		Scene scene = button1.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/add-movie.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
	@FXML protected void listMovies(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/list-movies.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
	@FXML protected void editMovie(ActionEvent event){
		Scene scene = button3.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/edit-movie.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
	@FXML protected void deleteMovie(ActionEvent event){
		Scene scene = button4.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/managemovies/delete-movie.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
	@FXML protected void back(ActionEvent event){
		Scene scene = button5.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/menu.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}

}




