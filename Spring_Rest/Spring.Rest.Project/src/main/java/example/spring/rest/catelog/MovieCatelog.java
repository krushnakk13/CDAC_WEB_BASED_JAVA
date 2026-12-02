package example.spring.rest.catelog;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import example.spring.rest.entity.Movie;

public class MovieCatelog {
	
	private static Map<Integer,	Movie> allMovies;
	
	static {
		allMovies = new HashMap<>();
		
		Movie m1 = new Movie(101,"Dhurandar","Inspiration",1234);
		Movie m2 = new Movie(102,"Chak de India","Inspiration",12534);
		Movie m3 = new Movie(103,"Dhurandar2","Inspiration",12345);
		Movie m4 = new Movie(104,"Tere Naam","Inspiration",12234);
		
		allMovies.put(m1.getMovieId(), m1);
		allMovies.put(m2.getMovieId(), m2);
		allMovies.put(m3.getMovieId(), m3);
		allMovies.put(m4.getMovieId(), m4);
		
		
	}
	
	public static Collection<Movie> getAllMovies(){
		return allMovies.values();
	}
	
	

}
