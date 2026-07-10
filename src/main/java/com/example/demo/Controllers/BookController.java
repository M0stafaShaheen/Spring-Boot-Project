package com.example.demo.Controllers;

import com.example.demo.model.Book; 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.BookService;

import jakarta.validation.Valid;


@RequestMapping("/api/books")
@RestController
public class BookController {
	
	@Autowired
	private BookService bookService; 

	@GetMapping ("/getAllBooks") 
	public List<Book> getAllBooks ()  { 
		return bookService.getAllBooks() ;  
	}
	
	@GetMapping("/filterByPrice")
	public List<Book> filterByPrice(@RequestParam double limit) {
		return bookService.filterByPrice(limit) ;  
	}
	
	@GetMapping ("/getById") 
	public Book getyById (@RequestParam long id) { 
		return bookService.getById(id) ; 
	}
	
	@PostMapping("/{auther_id}/addBook")
	public String addBook(@PathVariable Long auther_id,@Valid @RequestBody Book book ) {
		bookService.addBook(auther_id , book);  
		return "Book saved successfully";
	}
	
	@PutMapping("/{auther_id}/updateBook")
	public String updateBook(@PathVariable long auther_id , @Valid @RequestBody Book book) {
		bookService.updateBook(auther_id ,  book) ; 
		return "Book Updated successfully" ;  

	}
	
	@DeleteMapping("/deleteBook")
	public String deleteBook(@RequestParam long id) {
		bookService.delateBook(id) ; 
		return "Book deleted successfully" ;  

	}
	
	@GetMapping("/getBookByAutherId/{id}")
	public List<Book> findByAutherId(@PathVariable long id) {
		return bookService.getBookByAutherId(id) ; 
	}
	
	
	
}
