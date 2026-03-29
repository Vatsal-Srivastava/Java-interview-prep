package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Profile("beancreation")
@Component
public class ProfilingExampleMain {
	@Value("${appusername}")
	String username;

	@Value("${password}")
	String password;

	@PostConstruct
	public void init() {
		System.out.println("Username: " + username + " password : " + password);
	}
}

//Notes
//Spring Boot’s property resolution order (simplified):
//
//Command-line arguments
//
//Java System properties (System.getProperties()) ✅ ← this is where user.name lives
//
//Environment variables
//
//application.properties / application.yml
//
//Default values in code
