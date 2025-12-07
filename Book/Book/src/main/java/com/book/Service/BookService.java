package com.book.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.Dao.BookDao;
import com.book.Entity.Book;


@Service
public class BookService {

	@Autowired
	BookDao Dao; 
	
	public Book savebook(Book book) {
		// TODO Auto-generated method stub
		return Dao.savebook(book);
	}

	public List<Book> getbooks() {
		// TODO Auto-generated method stub
		return Dao.getbooks();
	}

	public String deleteByID(long id) {
		// TODO Auto-generated method stub
		return Dao.deleteByID(id);
	}

	public Optional<Book> findById(long id) {
		// TODO Auto-generated method stub
		return Dao.findById(id);
	}

	

	
	
	

}
