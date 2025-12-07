package com.book.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.book.Entity.Book;


public interface BookRepo extends JpaRepository<Book, Long>  {

	
	Book save(Book book);

	Optional<Book> findById(long id);

	void deleteById(long id);
	
	

}
