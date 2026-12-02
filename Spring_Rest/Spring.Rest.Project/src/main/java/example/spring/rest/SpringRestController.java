package example.spring.rest;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringRestController {
	
	@GetMapping("/hello")
	public  String helloWorld() {
		return "Hello";
	}
	
	@GetMapping("/founder")
	public Founder getFounder() {
		return new Founder("james" , "Bond" , 45);
	}
	
	@GetMapping("/founders")
	public List<Founder> getAllFounder() {
		Founder f1 =  new Founder("james" , "Bond" , 45);
		Founder f2 =  new Founder("james" , "Jonh" , 50);
		
		
		return Arrays.asList(f1,f2);
		
		
	}

}
