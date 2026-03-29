package com.vatsal.interviewprep.java.SpringBoot.a01_introduction;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("intro")
//@Component                       //Calls Default constructor
public class ComponentVsBean {
	String username;
	String email;

	public ComponentVsBean(String username, String email) { // This will cause an error because @component calls default
															// constructor by default. Error: Parameter 0 of constructor
															// in
															// com.vatsal.interviewprep.java.SpringBoot.a01_introduction.SampleUserClass
															// required a bean of type 'java.lang.String' that could not
															// be found.
		this.username = username;
		this.email = email;

		// For this to be handled we need to use @Bean Annotation
		// Commenting component here and declaring bean under @configuration
		// will pass value here avoiding error

		// If both are given @Bean > @Component
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
