package com.vatsal.interviewprep.java.SpringBoot.a03_Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("aop")
@RestController
@RequestMapping(value = "/api")
public class AOPMain {
	
	@Autowired
	EmployeeUtilAop emp;
	
	@GetMapping(path = "/fetchEmployee")
	public String fetchEmployee() {
		emp.fetchEmployeeMethod();
		return "Item Fetched";
	}
}
