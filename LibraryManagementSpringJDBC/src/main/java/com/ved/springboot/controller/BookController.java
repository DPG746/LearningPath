package com.ved.springboot.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ved.springboot.model.Book;
import com.ved.springboot.service.BookService;

@Controller
public class BookController {
		
	private BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}
	
	
	//add book
	@GetMapping({"/","/addbooks"})
	public String addBook(){
		return "addBook";
		
	}
	
	
	//save book
	@PostMapping("/savebooks")
	public String saveBookData(@ModelAttribute Book book) {
		
		bookService.saveBook(book);
		
		return "success";
		
		
		
	}
	@GetMapping("/viewbooks")
	public String viewBooks(Model model) {
		model.addAttribute("books",bookService.getallBooks());
		return "viewBooks";
	}
	
	@GetMapping("/search")
	public String searchPage() {
	    return "searchBook";
	}
	
	@GetMapping("/searchResult")
	public String searchBooks(@RequestParam String category, Model model) {
		
		model.addAttribute("books",bookService.searchbyCategory(category));
		return "searchBook";
	}
	
	@GetMapping("/delete")
	public String deletePage() {
	    return "deleteBooks";
	}
	
	@GetMapping("/deleteBook")
	public String deleteBook(@RequestParam int id) {
		
		bookService.deletebyId(id);
		return "deleteBooks";
	}
	
	
	
	
}
