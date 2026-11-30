package example.spring.boot;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import world.Country;

@SpringBootApplication(scanBasePackages = {"world"})
public class SpringBootProjectApplication {
	
	@Bean
	public List<String> countries(){
		return Arrays.asList("India" , "Usa" , "England");
		
		
	}

	public static void main(String[] args) {
		
		ApplicationContext appCtx  = 
		SpringApplication.run(SpringBootProjectApplication.class, args);
		
		List<String> allCountries =(List<String>) appCtx.getBean("countries");
		allCountries.stream().forEach(country -> System.out.println(country));
		
		Country ctr = appCtx.getBean(Country.class);
	}

}
