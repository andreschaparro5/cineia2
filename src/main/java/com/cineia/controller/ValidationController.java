package com.cineia.controller;

import com.cineia.utils.Validations;


/**
 * ValidationController class responsible for managing the validation logic.
 */
public class ValidationController {
    /**
     * Constructs an {@code AppController} .
     *
     */
    public ValidationController() {
		
    }
    
    public boolean isValidEmail(String email){ 
		return Validations.isValidEmail(email);
	}
	
	public boolean isValidDuration(String hours){
		return Validations.isValidDuration(hours);
	}
	
	public boolean isValidStars(int starts){
		return Validations.isValidStars(starts);
	}
	
	public boolean areInputsValid(String[] inputs){
		return Validations.areInputsValid(inputs);
	}
	
	public boolean isValidYear(String year){
		return Validations.isValidYear(year);
	}
}
