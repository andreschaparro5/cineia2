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
import com.cineia.utils.Validations;

/**
 * Controlador para la vista principal de la aplicación
 */
public class AddMoviePage {
	@FXML
	private Button button1;
	
	@FXML
	private Button button2;
	
	@FXML
	private TextField idField;
	
	@FXML
	private TextField titleField;
	
	@FXML
	private TextField genreField;
	
	@FXML
	private TextField yearField;
	
	@FXML
	private TextField directorField;
	
	@FXML
	private TextField durationField;

	@FXML
	private Label messageErrorField;
	
	@FXML protected void addMovie(ActionEvent event){
		String id = idField.getText();
		String title = titleField.getText();
		String genre = genreField.getText();
		String year = yearField.getText();
		String director = directorField.getText();
		String duration = durationField.getText();

		String[] entradas = {id, title, genre, year, director, duration};
		if(!(Validations.areInputsValid(entradas))) {
			messageErrorField.setText("Todos los campos son obligatorios");
			return;
		}

		if(!(Validations.isValidYear(year))) {
			messageErrorField.setText("Año invalido");
			return;
		}

		if(!(Validations.isValidDuration(duration))) {
			messageErrorField.setText("Duracion invalida");
			return;
		}
		
		messageErrorField.setText("");

		Main.appCtrl.addMovie(
			id,
			title,
			genre,
			Integer.parseInt(year),
			director,
			Double.parseDouble(duration)
		);
		
		Scene scene = button1.getScene();
		
		try{
			Parent appPage = FXMLLoader.load(getClass().getResource("/com/cineia/views/manage-movies.fxml"));
			scene.setRoot(appPage);
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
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




