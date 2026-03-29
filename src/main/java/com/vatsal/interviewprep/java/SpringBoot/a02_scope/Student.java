package com.vatsal.interviewprep.java.SpringBoot.a02_scope;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Profile("scope")
@Component
@Scope("prototype") //Uncomment for REQUEST Example 
public class Student {
	@Autowired
	User user;
	public Student() {
		System.out.println("Student Instance Initialization");
	}
	
	@PostConstruct
	public void init() {
		System.out.println("Student Object hashcode: "+this.hashCode() +". User Object HashCode: "+user.hashCode());
	}
}
