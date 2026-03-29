package com.vatsal.interviewprep.java.SpringBoot.a02_scope.QualifierDynamic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Profile("beancreation")
@RestController
@RequestMapping(value = "/api")
public class UserControllerBeanExample {
	@Qualifier("onlineOrderObj")
	@Autowired
	private Order onlineOrderObj;

	@Qualifier("offlineOrderObj")
	@Autowired
	private Order offlineOrderObj;

	@PostMapping("/createOrder")
	public ResponseEntity<String> createOrder(@RequestParam boolean isOnlineOrder) {
		if (isOnlineOrder) {
			onlineOrderObj.createOrder();
		} else {
			offlineOrderObj.createOrder();
		}
		return ResponseEntity.ok("");
	}
}
//This class has been created to see usage of qualifier in dynamic action when user chooses which bean to inject at runtime