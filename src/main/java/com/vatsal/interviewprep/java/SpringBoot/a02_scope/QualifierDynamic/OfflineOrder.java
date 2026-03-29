package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("beancreation")
@Qualifier("offlineOrderObj")
@Component
public class OfflineOrder implements Order {

	public OfflineOrder() {
		System.out.println("Offline Order Initialized");
	}

	@Override
	public void createOrder() {
		System.out.println("Created Offline Order");
	}

}
