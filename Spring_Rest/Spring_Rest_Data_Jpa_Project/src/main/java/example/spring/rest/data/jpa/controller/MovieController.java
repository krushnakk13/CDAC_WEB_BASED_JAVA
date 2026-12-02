package example.spring.rest.data.jpa.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;

import example.spring.rest.data.jpa.entity.Movie;
import example.spring.rest.data.jpa.exception.MovieNotFoundException;
import example.spring.rest.data.jpa.service.MovieService;

@RestController
@RequestMapping("/movies")
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@PostMapping()
	public String addMovieInDb(@RequestBody Movie newMovie) {
		System.out.println("Movie recevied for creation: " + newMovie);
		movieService.createMovieInDb(newMovie);
		return "Movie addd Successfully";
	}
	
	
	
	@GetMapping()
	public Collection<Movie> getAllMovies(){
		return movieService.getAllMovies();
	}
	
	@GetMapping("/with-genre/{genre}")
	public Collection<Movie> getMovieByGenre(@PathVariable String genre){
		return movieService.getMovieByGenre(genre);
	}
	
	@GetMapping("/with-duration-less-than/{duration}")
	public Collection<Movie> getMovieByDuration(@PathVariable int duration){
		return movieService.getMovieByDuration(duration);
	}
	
	
	//1ST VERSION
//	@GetMapping("/{ID}")
//	public Movie getMovie(@PathVariable("ID") Integer movieId) {
//		return  movieService.getMovieById(movieId);	
//	}
//	
	
	
	//2ND VERSION
//	@GetMapping("/{ID}")
//	public Movie getMovie(@PathVariable("ID") Integer movieId) {
//		Movie foundMovie =   movieService.getMovieById(movieId);	
//		System.out.println(foundMovie);
//		if(foundMovie==null)
//			throw new MovieNotFoundException("Unable to find movie with given ID", movieId);
//		return foundMovie;
//	}
	
	//3RD VERSION
	@GetMapping("/{ID}")
	public ResponseEntity<Movie>getMovie(@PathVariable("ID") Integer movieId) 
	{
		Movie foundMovie =   movieService.getMovieById(movieId);	
		ResponseEntity<Movie> responseEntity = ResponseEntity.notFound().build();
		if(foundMovie != null)//movie is found
			responseEntity = ResponseEntity.ok(foundMovie);
		return responseEntity;
			
			
	}
	
	
	@PutMapping()
	public String updateMovieInDb(@RequestBody Movie updatedMovie) {
		System.out.println("Movie recevied for creation: " + updatedMovie);
		movieService.updateMovie(updatedMovie);
		return "Movie Update Successfully";
	}
	
	
	
	@DeleteMapping("/{movieId}")
	public String deleteMovie(@PathVariable Integer movieId) {
		
		movieService.deleteMovieById(movieId);
		
		return "Movie Delete Successfully...!";
		
		
	}

}
