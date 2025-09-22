package com.cineia.viewcontroller.managemovies;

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

public class ListMoviesPage {
	@FXML
	private Label listMovies;
	
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;

	
	@FXML protected void show(ActionEvent event){
		listMovies.setText(Main.appCtrl.getMovies());
	}
	
	@FXML protected void back(ActionEvent event){
		Scene scene = button2.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}

}




