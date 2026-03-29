package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Profile("beancreation")
@Component
public class DBConnection {
	@Autowired(required = false)
	MySQLConnection mySQLConnection;
	
	@Autowired(required = false)
	NoSQLConnection noSQLConnection;
	
	@PostConstruct
	public void init() {
		System.out.println("DB Connection Bean creation with below dependency/ies :");
		System.out.println("is MySQLConnection Object Null: "+ Objects.isNull(mySQLConnection));
		System.out.println("is NoSQLConnection Object Null: "+ Objects.isNull(noSQLConnection));
	}
}

//NOTES

//@ConditionalOnProperty → boolean switch → controls whether the bean loads or not.
//
//@Value → actual value injection → lets you use numbers, strings, etc. inside your code once the bean is active.

//Use Case 1
//We want to create only one bean either MySQLConnection or NoSQLConnection
//
//Use Case 2
//We have two component sharing same codebase, but 1 component needs MySqlConnection and other needs NoSQLConnection