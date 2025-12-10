package com.siddu.students.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	
	@GetMapping("/")
	public String hello() {
		
		return "Hello Siddu, Welcome to REST API ";
	}
	
	
	
	
}
