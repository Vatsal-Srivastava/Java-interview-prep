package com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.profile.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vatsal.interviewprep.java.SpringBoot.a99_Microservices.EventFlow_Orchestrator.profile.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}
