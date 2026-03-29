package com.vatsal.interviewprep.java.SpringBoot.a01_introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("intro")
@Configuration
public class AppConfig {

	@Bean
	public ComponentVsBean createUserBean() {
		return new ComponentVsBean("Vatsal", "vatsal@email.com");
	}

//	@Bean
//	public ComponentVsBean createUser2Bean() { // Will create another bean(object) to decide between the two user
//												// qualifier
//		return new ComponentVsBean("Vatsal2", "vatsal2@email.com");
//	}
}
