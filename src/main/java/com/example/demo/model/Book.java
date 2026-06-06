package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Book {

	
	@Id
	@Column (name = "Book_Id")
	private long id ;
	
	@NotBlank ( message = "Book name is mandatory")
	private String name ; 
	@Min (value = 50 ,  message = " min price is 100$")
	@Max (value = 5000, message = " max price is 5000$  ")
	private double price ;
	
	@ManyToOne()
	@JoinColumn (name = "auther_id")
	private Auther auther ;  
	
	
	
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public Book() { 
		
	}
	
	public Book(long id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	} 
	
	
	
	
	
	
	
}
