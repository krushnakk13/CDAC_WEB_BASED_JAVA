package example.spring.rest.data.jpa.service;

import java.util.Collection;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import example.spring.rest.data.jpa.entity.Movie;
import example.spring.rest.data.jpa.repo.MovieRepository;


@Service
public class MovieService  {
	
	@Autowired
	private MovieRepository movieRepo;
	
	
	public String createMovieInDb(Movie e) {
		
		movieRepo.save(e);
		return "Movie Add Sucessfully...!";
	}
	
//	
	public Movie getMovieById(Integer movieId) {
//		Movie foundMovie=null;
//		Optional<Movie> opRef =  movieRepo.findById(movieId);
//		if(opRef.isPresent())
//			foundMovie = opRef.get();
//		return foundMovie;
		
		return movieRepo.findById(movieId).orElse(null);
		 
	 		
	 }
	
	
	public Collection<Movie> getAllMovies(){
		
		return movieRepo.findAll();
		
		
	}
	
	
	
	public void deleteMovieById(Integer  movieId) {
		movieRepo.deleteById(movieId);
		
	}
	
	
	public void updateMovie(Movie updatedMovie) {
		movieRepo.save(updatedMovie);
		
	}
	
	
	public Collection<Movie> getMovieByGenre(String genre){
		return movieRepo.findByGenre(genre);
	}
	
	public Collection<Movie> getMovieByDuration(int duration){
		return movieRepo.findByDuration(duration);
	}

}
