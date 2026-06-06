package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Auther;
import com.example.demo.service.AutherService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/authers")
public class AutherController {
	
	
	@Autowired
	private AutherService autherService ; 

	@GetMapping ("/getAllAuthers") 
	public List<Auther> getAllAuthers ()  { 
		return autherService.getAllAuthers() ;  
	}
	
	@PostMapping("/addAuther")
	public String addAuther(@Valid @RequestBody Auther auther) {
		autherService.addAuther(auther);  
		return "auther saved successfully";
	}
}
