package com.example.demo.service;

import com.example.demo.model.Book;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.BookRepository;

@Service
public class BookService {
	
	
	@Autowired
	private BookRepository bookRepository ; 
	
	public List<Book> getAllBooks ( ) { 
		return bookRepository.findAll();
	}
	
	public Book getById (long id) { 
		return bookRepository.findById(id).orElseThrow();  
	}
	
	public void addBook (Book book) {
		bookRepository.save(book) ;
	}
	
	public void updateBook (Book book) { 
		bookRepository.save(book); 
	}
	public void delateBook  (long id) { 
		bookRepository.deleteById(id);
	}

	public List<Book> getBookByAutherId (long id) { 
		return bookRepository.findByAutherId(id) ; 
	}
	
}
