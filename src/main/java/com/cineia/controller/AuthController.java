package com.cineia.controller;

import com.cineia.service.AuthService;

public class AuthController {
	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	public AuthService getAuthService(){
		return authService;
	}
	/**
	 * Metodo para iniciar sesión
	 * */
	public String iniciarSesion(String[] credenciales) {
		return authService.iniciarSesion(credenciales[0], credenciales[1]) ? authService.getUsuarioActual().toString() : null;
	}
	
	/**
	 * Metodo para registrar el usuario
	 * */
	public boolean registrarUsuario(String[] datos) {
		return authService.registrarUsuario(datos[0], datos[1], datos[2], datos[3]) ? true : false;
	}
	
	/**
	 * Metodo para eliminar la cuenta
	 * */
	public boolean eliminarCuenta(String[] credenciales) {
		return authService.eliminarCuenta(credenciales[0], credenciales[1]) ? true : false;
	}
	
	/**
	 * Actualizar información
	 * */
	public boolean actualizarInformacionUsuario(String idActual, String nuevoId, String nuevoNombre, String nuevoCorreo, String nuevaPassword) {
		return authService.actualizarUsuario(idActual, nuevoId, nuevoNombre, nuevoCorreo, nuevaPassword);
	}
	
	// idActual, nuevoId, nuevoNombre, nuevoCorreo, nuevaPassword
	public String[] obtenerDatosActualizacion(String[] datos) {
		return datos;
	}
}
