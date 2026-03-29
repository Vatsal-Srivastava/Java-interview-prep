package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("beancreation")
@Component
@ConditionalOnProperty(prefix = "nosqlconnection", value="enabled", havingValue = "true", matchIfMissing = false)
public class NoSQLConnection {
	public NoSQLConnection() {
		System.out.println("Initialization of NoSQLConnection Bean");
	}
}
