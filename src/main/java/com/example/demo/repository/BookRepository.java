package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{
	
	List<Book> findByAutherId(long id) ; 
	
	
	@Query("select b from Book b where b.price <= ?1 ")
	List<Book> filterByPrice (double limit) ; 

}
