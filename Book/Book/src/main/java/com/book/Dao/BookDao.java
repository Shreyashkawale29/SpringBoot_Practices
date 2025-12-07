package com.book.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.book.Entity.Book;
import com.book.Repo.BookRepo;


@Repository
public class BookDao {
	
	@Autowired
	BookRepo repo;

	public Book savebook(Book book) {
		// TODO Auto-generated method stub
		return repo.save(book);
	}

	public List<Book> getbooks() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public String deleteByID(long id) {
		Book book =repo.findById(id).get();
		 if(book!=null) {
			 repo.deleteById(id);
			 return "Book deleted Successfully...";
		 }
		return "Student Not Found with ID";
	}

	public Optional<Book> findById(long id) {
		// TODO Auto-generated method stub
		return repo.findById(id);
	}

	

	

	
	
	

}
