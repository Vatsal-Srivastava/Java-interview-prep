package com.vatsal.interviewprep.java.SpringBoot.a02_scope;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Profile("scope")
@RestController
//@Scope("prototype") //uncomment for prototype example
//@Scope("request") //uncomment for request example
//@Scope("singleton") //uncomment for singleton dependent on request scope example
@Scope("session") //uncomment for session example. Singleton scope in user
@RequestMapping("/api/")
public class TestController {
	@Autowired
	User user;

//	@Autowired
//	Student student; //Comment for singleton dependent on request scope example

	public TestController() {
		System.out.println("TestController1 instance initialization");
	}

	@PostConstruct
	public void init() {
//		System.out.println("TestController1 Object Hashcode :" + this.hashCode() + ". User object Hashcode :"
//				+ user.hashCode() + ". Student Object Hashcode: " + student.hashCode());
		System.out.println("TestController1 Object Hashcode :" + this.hashCode() + ". User object Hashcode :"
				+ user.hashCode());
	}

	@GetMapping(path = "/fetchUser")
	public ResponseEntity<String> getUserDetails() {
		System.out.println("Fetch User Api Invoked");
		return ResponseEntity.status(HttpStatus.OK).body("");
	}
	
	@GetMapping(path = "/logout")
	public ResponseEntity<String> getUserDetails(HttpServletRequest request) {
		System.out.println("End the session");
		HttpSession session = request.getSession();
		session.invalidate();
		return ResponseEntity.status(HttpStatus.OK).body("");
	}
}

//PROTOYPE
// Running this Profile will show how the Student, User and TestController1, bean is created and represented through HashCode 
// We will notice that student HashCode remain same on hitting API since it is singleton but both user and TestController1 will have different because it is prototype scoped

//REQUEST
//request on TestController, request on User, prototype on Student
//Per request we will see User will remain same both in TestController and Student, i.e user object remains same in one HTTP request

//SESSION
//fetch user two times second time test controller bean will not be created since session is not over after calling logout API. We can see that new bean is created for TestController but user bean remains same