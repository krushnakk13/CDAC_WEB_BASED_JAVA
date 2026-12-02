package example.spring.rest.data.jpa.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MovieNotFoundException extends RuntimeException {
	
	private Integer invalidMovieId;
	public MovieNotFoundException(String errorMessage , Integer invalidMovieId) {
		super(errorMessage);
		this.invalidMovieId=invalidMovieId;
		
	}
	
	@Override
	public String getMessage() {
		return super.getMessage() + " : " + invalidMovieId;
	}

}
