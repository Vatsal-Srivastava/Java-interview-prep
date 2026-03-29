package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.events;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserEventProducer {
	private static final String USER_CREATED_TOPIC = "user.created";

	private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

	public UserEventProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void publishUserCreatedEvent(UserCreatedEvent event) {
		kafkaTemplate.send(USER_CREATED_TOPIC, event.getUserId().toString(), event);
	}
}
