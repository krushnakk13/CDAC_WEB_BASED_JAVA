package example.spring.rest.data.jpa.repo;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import example.spring.rest.data.jpa.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
	
	Collection<Movie> findByGenre(String genre);
	//THis methopd is used to fetaching movie based upon their genre
	
	
	@Query("Select m from Movie m where m.duration < :dur")
	Collection<Movie> findByDuration(@Param("dur") int duration);
	//This method is used for featching 
	
	

}
