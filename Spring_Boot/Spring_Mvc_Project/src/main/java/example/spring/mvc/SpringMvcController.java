package example.spring.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;


@Controller //Marks the class as a controller specific class
public class SpringMvcController {
	
	
	@GetMapping("/hello")
	public String getHome() {
		System.out.println("Request is  Recieved...");
		String viewName= "helloWorld";
		
		return viewName;
		
	}
	
	@GetMapping("/signIn")
	public String getLogin() {
		return "logIn";
	}
	
	
	/*@PostMapping("/doValidate")
	public String getValidationResult(HttpServletRequest request) {
		String resultPage = "failure";
		String user_name = request.getParameter("uid");
		String user_password = request.getParameter("pwd");
		
		User currentUser = new User(user_name, user_password);
		boolean success = UserValidator.isValid(currentUser);
		
		if(success)
			resultPage = "success";
		return resultPage;
		
	}*/
	
	@PostMapping("/doValidate") //uid       //pwd
	public String getValidationResult(@RequestParam("uid") String userId ,
			@RequestParam("pwd") String password) {
		String resultPage = "failure";
		
		
		User currentUser = new User(userId, password);
		boolean success = UserValidator.isValid(currentUser);
		
		if(success)
			resultPage = "success";
		return resultPage;
		
	}
	
	
	

}
