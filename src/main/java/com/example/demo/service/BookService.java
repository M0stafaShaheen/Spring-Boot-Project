package com.example.demo.service;

import com.example.demo.model.Auther;
import com.example.demo.model.Book;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.AutherRepository;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {
	
	
	@Autowired
	private BookRepository bookRepository ; 
	
	@Autowired
	private AutherRepository autherRepository ; 
	
	
	public List<Book> getAllBooks ( ) { 
		return bookRepository.findAll();
	}
	
	public Book getById (long id) { 
		return bookRepository.findById(id).orElseThrow();  
	}
	
	public void addBook (long auther_id ,  Book request) {
		
		Auther auther = autherRepository.findById(auther_id)
                .orElseThrow(() ->
                        new RuntimeException("Author not found"));
		
		 Book book = new Book(); 
		 
		    book.setId(request.getId());
		    book.setName(request.getName());
		    book.setPrice(request.getPrice());
		    book.setAuther(auther);
		    
		bookRepository.save(book) ;
	}
	
	public void updateBook (long auther_id , Book request) {
		Auther auther = autherRepository.findById(auther_id)
                .orElseThrow(() ->
                        new RuntimeException("Author not found"));
		
		 Book book = new Book(); 
		 
		    book.setId(request.getId());
		    book.setName(request.getName());
		    book.setPrice(request.getPrice());
		    book.setAuther(auther);
		    
		
		bookRepository.save(book) ; 
	}
	public void delateBook  (long id) { 
		bookRepository.deleteById(id);
	}

	public List<Book> getBookByAutherId (long id) { 
		return bookRepository.findByAutherId(id) ; 
	}
	
	public List<Book> filterByPrice (double limit) {  
		return bookRepository.filterByPrice(limit) ; 
	}
	 
	
}
