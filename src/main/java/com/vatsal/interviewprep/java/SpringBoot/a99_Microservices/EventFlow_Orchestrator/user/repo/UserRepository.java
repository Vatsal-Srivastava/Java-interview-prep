package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.user.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);
}
