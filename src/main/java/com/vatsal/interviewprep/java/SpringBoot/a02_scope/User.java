package com.vatsal.interviewprep.java.SpringBoot.a02_scope;

import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Profile("scope")
@Component
//@Scope("prototype") //uncomment for prototype example
//@Scope("request") //uncomment for request example
//@Scope(value="request", proxyMode = ScopedProxyMode.TARGET_CLASS) //uncomment for singleton dependent on request scope example //You will get this error unless you use ProxyMode Error creating bean with name 'testController': Unsatisfied dependency expressed through field 'user': Error creating bean with name 'user': Scope 'request' is not active for the current thread; consider defining a scoped proxy for this bean if you intend to refer to it from a singleton
//Singleton for session example
public class User {
	public User() {
		System.out.println("User Initialization");
	}

	@PostConstruct
	public void init() {
		System.out.println("User object hashcode: " + this.hashCode());
	}
}
