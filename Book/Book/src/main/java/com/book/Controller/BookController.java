package com.book.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.book.Entity.Book;
import com.book.Service.BookService;


@RestController
@RequestMapping("/book")
public class BookController {
	
	@Autowired
	BookService service;
	
	@PostMapping("/savebook")
	public Book savebook(@RequestBody Book book) {
		return service.savebook(book);
	}
	
	@GetMapping("/getbooks")
	public List<Book> getbooks() {
		return service.getbooks();
	}
	
	@DeleteMapping("/delete")
	public String deleteByID(@RequestParam long id) {
		return service.deleteByID(id);
	}
	
	@GetMapping("/find/id")
	public Optional<Book> findById(@RequestParam long id) {
		return service.findById(id);
		
	}

}
