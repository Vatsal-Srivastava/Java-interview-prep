package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.service;

import org.springframework.stereotype.Service;

import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.entity.User;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.events.UserCreatedEvent;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.events.UserEventProducer;
import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final UserEventProducer userEventProducer;

	public UserService(UserRepository userRespository, UserEventProducer userEventProducer) {
		this.userRepository = userRespository;
		this.userEventProducer = userEventProducer;

	}

	@Transactional
	public User createUser(User user) {
		if (userRepository.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email Already exists");
		}

		User savedUser = userRepository.save(user);

		UserCreatedEvent event = new UserCreatedEvent(savedUser.getId(), savedUser.getEmail(), savedUser.getName());

		userEventProducer.publishUserCreatedEvent(event);
		return savedUser;
	}
}

////2. Save to DB
//		User savedUser = userRepository.save(user);
//
//		// 3. Publish event
//		UserCreatedEvent event = new UserCreatedEvent(
//				savedUser.getId(),
//				savedUser.getEmail(),
//				savedUser.getName()
//		);
//
//		eventProducer.publishUserCreatedEvent(event);
//
//		return savedUser;
