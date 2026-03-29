package com.vatsal.interviewprep.java.SpringBoot.a03_Transaction;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("aop")
@Component
@Aspect
public class LoggingAspectAOP {
	
	@Before("execution(* com.vatsal.interviewprep.java.SpringBoot.a03_Transaction.AOPMain.*())")
	public void beforeMethod() throws Throwable{
		System.out.println("Inside Before Method Aspect");
	}
	
	@After("execution(* com.vatsal.interviewprep.java.SpringBoot.a03_Transaction.AOPMain.*())")
	public void afterMethod() throws Throwable{
		System.out.println("Inside After Method Aspect");
	}
	
//	@Before("execution(public String com.vatsal.interviewprep.java.SpringBoot.a03_Transaction.AOPMain.fetchEmployee())")
//	public void beforeMethod() {
//		System.out.println("Inside Before Method Aspect");
//	}
	
//	@After
}

//NOTES
// (*) Wildcard - Matches any single item
// (..) Wildcard - Matches none or multiple
