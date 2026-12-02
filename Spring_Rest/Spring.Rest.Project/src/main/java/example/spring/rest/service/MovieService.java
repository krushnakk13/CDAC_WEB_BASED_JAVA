package example.spring.rest.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.catelog.MovieCatelog;
import example.spring.rest.dao.MovieDao;
import example.spring.rest.entity.Movie;

@Service
public class MovieService {
	@Autowired
	private MovieDao movieDao;
	
    public Collection<Movie> getAllMovies(){
    	
    	Collection<Movie> allMovies = movieDao.getAllMovies();
    	allMovies.stream().forEach(movie->movie.setTitle(movie.getTitle().toUpperCase()));
		
		return allMovies;
		
	}

    
    
}
