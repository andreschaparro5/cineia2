package com.cineia.controller;

import com.cineia.Main;
import com.cineia.model.*;
import com.cineia.persistence.JsonDAO;
import com.cineia.service.MovieService;
import com.cineia.service.RecommendationService;
import com.cineia.utils.Validaciones;

import java.util.*;
import java.util.stream.Collectors;

public class AppController {
    private final JsonDAO dao;
    private final MovieService movieService;
    private final RecommendationService recommendationService;
    private AuthController authController;
    private List<Usuario> users;
    private List<Pelicula> movies;
    private List<Calificacion> ratings;

    public AppController(JsonDAO dao) {
        this.dao = dao;
        this.movieService = new MovieService();
        this.recommendationService = new RecommendationService();
        this.authController = Main.authCtrl;
        loadData();
    }

    public void setAuthController(AuthController authController) {
        this.authController = authController;
    }
    
    public AuthController getAuthController(){
		return authController;
	}

    public JsonDAO getDao() {
        return dao;
    }

    private void loadData() {
        this.users = dao.loadUsers();
        this.movies = dao.loadMovies();
        this.ratings = dao.loadRatings();
    }

    public void addMovie(String id, String title, String genre, int year, String director, double duration) {
        if (movies.stream().anyMatch(m -> m.getId().equals(id))) {
            return;
        }
        
        if (!Validaciones.duracionValida(String.valueOf(duration))) { //Me toco cambiar esto a String.valueOf() para que no entrara en conflicto con las validaciones
            return;
        }
        
        Pelicula movie = new Pelicula(id, title, genre, year, director, duration);
        movies.add(movie);
        dao.saveMovies(movies);
    }
	
	public String getMovies(){
		String moviesText = "";
		
		for(Pelicula movie : movies){
			moviesText += movie.toString();
		}
		
		return moviesText;
	}
	
    public void rateMovie(Usuario usuario, String movieId, int stars) {
        //~ view.listMovies(movies);
        
        Optional<Pelicula> movieOpt = movies.stream()
                .filter(m -> m.getId().equals(movieId))
                .findFirst();
        
        if (movieOpt.isEmpty()) {
            return;
        }
        
        //~ int stars = view.readInt("Estrellas (1-5)");
        
        if (!Validaciones.estrellasValida(stars)) {
            return;
        }
        
        Optional<Calificacion> existingRating = ratings.stream()
                .filter(r -> r.getUserId().equals(usuario.getId()) && 
                            r.getMovieId().equals(movieId))
                .findFirst();
        
        if (existingRating.isPresent()) {
            existingRating.get().setEstrellas(stars);
        } else {
            Calificacion newRating = new Calificacion(usuario.getId(), movieId, stars);
            ratings.add(newRating);
        }
        
        dao.saveRatings(ratings);
    }

	// TODO: arreglar esta basura
    private void showReports() {
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);
        Map<String, String> movieTitles = movies.stream()
                .collect(Collectors.toMap(Pelicula::getId, Pelicula::getTitulo));
        
        //~ view.showTopRatedMovies(averageRatings, movieTitles);
        
        List<String> activeUsers = movieService.getMostActiveUsers(ratings, 5);
        activeUsers.forEach(userId -> {
            Optional<Usuario> user = users.stream()
                    .filter(u -> u.getId().equals(userId))
                    .findFirst();
            user.ifPresent(u -> System.out.println(u.getNombre() + " (" + u.getId() + ")"));
        });
    }

    public String showRecommendations(Usuario usuario) {
        Map<String, Double> recommendations = recommendationService.getRecommendations(
            usuario.getId(), ratings, 10);
        
        Map<String, Double> averageRatings = movieService.calculateAverageRatings(ratings);
        
        // Recomendaciones personalizadas
        if (recommendations.isEmpty()) {
            return "No hay recomendaciones disponibles para ti todavía. \n ¡Califica más películas para obtener recomendaciones mejores!";
        }
        
		String data = "";
        
		recommendations.forEach((movieId, predictedRating) -> {
			Optional<Pelicula> movieOpt = movies.stream()
					.filter(m -> m.getId().equals(movieId))
					.findFirst();
			
			if (movieOpt.isPresent()) {
				Pelicula movie = movieOpt.get();
				double avgRating = averageRatings.getOrDefault(movieId, 0.0);
				System.out.println("%s (%.2f horas) - %s - %s%n" + 
						movie.getTitulo() + movie.getDuracion() + 
						movie.getGenero() + movie.getDirector() +
						"   Predicción: %.2f | Rating promedio: %.2f%n%n" + 
						predictedRating + 
						avgRating);
			}
		});
		return data;
	}

    //~ private void manageSettings(Usuario usuario) {
        //~ boolean back = false;
        
        //~ while (!back) {
            //~ view.showSettingsMenu();
            //~ String option = view.readInput("");
            
            //~ switch (option) {
                //~ case "1" -> editarPerfil(usuario);
                //~ case "2" -> {
                    //~ if (authController.eliminarCuenta()) {
                        //~ ratings.removeIf(r -> r.getUserId().equals(usuario.getId()));
                        //~ dao.saveRatings(ratings);
                        //~ back = true;
                    //~ }
                //~ }
                //~ case "0" -> back = true;
                //~ default -> view.displayError("Opción inválida");
            //~ }
        //~ }
    //~ }

    public String editarPerfil(Usuario usuario, String[] datos) {
        String idActual = datos[0];
        String nuevoId = datos[1];
        String nuevoNombre = datos[2];
        String nuevoCorreo = datos[3];
        String nuevaPassword = datos[4];
        
        // Verificar que el ID actual coincida
        if (!idActual.equals(usuario.getId())) {
            return "El ID actual no coincide";
        }
        
        // Mantener valores actuales si los campos están vacíos
        if (nuevoId.isEmpty()) nuevoId = usuario.getId();
        if (nuevoNombre.isEmpty()) nuevoNombre = usuario.getNombre();
        if (nuevoCorreo.isEmpty()) nuevoCorreo = usuario.getCorreo();
        if (nuevaPassword.isEmpty()) nuevaPassword = usuario.getPassword();
        
        if (authController.actualizarInformacionUsuario(idActual, nuevoId, nuevoNombre, nuevoCorreo, nuevaPassword)) {
            
            // Si el ID cambió, actualizar las calificaciones
            if (!idActual.equals(nuevoId)) {
                for (Calificacion calificacion : ratings) {
                    if (calificacion.getUserId().equals(idActual)) {
                        calificacion.setUserId(nuevoId);
                    }
                }
                dao.saveRatings(ratings);
            }
            
            // Recargar datos
            loadData();
            
            return "Información actualizada correctamente";
        } else {
            return "Error al actualizar la información. Verifique que el nuevo ID o correo no estén en uso.";
        }
    }

    public String editMovie(
			String id, 
			String title, 
			String genre, 
			String yearStr, 
			String director,
			String durationStr
		) {
        Optional<Pelicula> movieOpt = movies.stream().filter(m -> m.getId().equals(id)).findFirst();
        
        if (movieOpt.isEmpty()) {
            return "Película no encontrada";
        }
        
        Pelicula movie = movieOpt.get();
        
        //~ String title = view.readInput("Título (" + movie.getTitulo() + ")");
        if (!title.isEmpty()) movie.setTitulo(title);
        
        //~ String genre = view.readInput("Género (" + movie.getGenero() + ")");
        if (!genre.isEmpty()) movie.setGenero(genre);
        
        //~ String yearStr = view.readInput("Año (" + movie.getAnio() + ")");
        if (!yearStr.isEmpty()) {
            try {
                int year = Integer.parseInt(yearStr);
                movie.setAnio(year);
            } catch (NumberFormatException e) {
                return "Formato de año invalido";
            }
        }
        
        //~ String director = view.readInput("Director (" + movie.getDirector() + ")");
        if (!director.isEmpty()) movie.setDirector(director);
        
        //~ String durationStr = view.readInput("Duración (" + movie.getDuracion() + ")");
        if (!durationStr.isEmpty()) {
            try {
                double duration = Double.parseDouble(durationStr);
                movie.setDuracion(duration);
            } catch (NumberFormatException e) {
				return "Formato de duración inválido";
            }
        }
        
        dao.saveMovies(movies);
        return "Película actualizada";
    }

    public boolean deleteMovie(String id) {
        boolean removed = movies.removeIf(m -> m.getId().equals(id));
        
        if (removed) {
            ratings.removeIf(r -> r.getMovieId().equals(id));
            dao.saveMovies(movies);
            dao.saveRatings(ratings);
            return true;
        } else {
            return false;
        }
    }
}

















