package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("beancreation")
@Qualifier("onlineOrderObj")
@Component
public class OnlineOrder implements Order {
	
	public OnlineOrder() {
		System.out.println("Online Order Initialized");
	}

	@Override
	public void createOrder() {
		System.out.println("Created Online Order");
	}

}
