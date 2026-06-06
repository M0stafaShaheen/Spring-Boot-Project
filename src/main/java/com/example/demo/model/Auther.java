package com.example.demo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Auther {
	
	@Id
	@Column ( name = "Auther_Id")
	private long id; 
	@NotBlank(message = "Auther name is mandatory")
	private String name ; 
	@Email
	@NotBlank (message = "Auther email is mandatory")
	private String email ;
	@OneToMany(mappedBy = "auther" , cascade = CascadeType.ALL)
	private List<Book> Books ; 
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Auther () {  
		
	}
	
	public Auther(long id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	} 
	
	
	
	

}
