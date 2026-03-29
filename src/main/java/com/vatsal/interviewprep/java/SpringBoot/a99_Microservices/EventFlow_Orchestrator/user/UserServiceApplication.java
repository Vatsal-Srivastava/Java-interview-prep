package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
@Profile("user")
public class UserServiceApplication {

}
