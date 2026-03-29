package com.vatsal.interviewprep.java.SpringBoot.a01_introduction;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("intro")
@RestController
@RequestMapping("/api")
public class MyController {
	@GetMapping("/firstapi")
	public String getData() {
		return "Hello World !!";
	}
}
