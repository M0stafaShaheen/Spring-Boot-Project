package com.example.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	

	@GetMapping("/hello")
	public String tellHello() { 
		return"hello" ; 
	}
	

}
