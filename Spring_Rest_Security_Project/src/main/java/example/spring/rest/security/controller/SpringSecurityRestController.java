package example.spring.rest.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringSecurityRestController {
	
	@GetMapping("/greet")  //No security
	public String doGreet() {
		return "Welcome to Spring Security";
	}
	
	@GetMapping("/regular") ///Authentication (Medium Security)
	public  String doRegular() {
		return "Doing Regular Work";
	}
	
	@GetMapping("/admin") //Authentication and Aurization (High Security)
	public  String doAdmin() {
		return "Doing Admin Work";
	}
	
	
}
