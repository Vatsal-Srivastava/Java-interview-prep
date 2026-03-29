package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.dto.UserCreateRequest;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.dto.UserResponse;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.entity.User;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	public ResponseEntity<UserResponse> createUser(@RequestBody UserCreateRequest request) {
		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		
		User savedUser = userService.createUser(user);
		
		UserResponse response = new UserResponse(savedUser.getId(), savedUser.getName(), savedUser.getEmail(), savedUser.getCreatedAt());
		
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
}
