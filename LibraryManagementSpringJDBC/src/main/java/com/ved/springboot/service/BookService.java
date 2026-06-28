package com.ved.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ved.springboot.Repository.BookRepository;
import com.ved.springboot.model.Book;

@Service
public class BookService {
	
	
	private BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	//Add Book
	public void saveBook(Book book) {
		bookRepository.save(book);
		
	}
	
	//view Book
	public List<Book> getallBooks(){
		return bookRepository.findAll();
		
		
	}
	
	//Search Book
	
	public List<Book> searchbyCategory(String category){
		return bookRepository.findByCategory(category);
	
	}
	
	public void deletebyId(int id) {
		bookRepository.deleteById(id);
		
	}
	
	
	
	

}
