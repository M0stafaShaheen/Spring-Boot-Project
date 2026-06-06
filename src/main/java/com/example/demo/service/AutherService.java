package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Auther;
import com.example.demo.repository.AutherRepository;

@Service
public class AutherService {
	
	@Autowired
	private AutherRepository autherRepository ; 
	
	public List<Auther> getAllAuthers ( ) { 
		return autherRepository.findAll();
	}
	
	public void addAuther (Auther auther) {
		autherRepository.save(auther) ;
	}

}
