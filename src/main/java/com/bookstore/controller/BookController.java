package com.bookstore.controller;

import java.util.List;
import java.util.Optional;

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
import org.springframework.data.domain.Page;
import com.bookstore.entity.BookEntity;
import com.bookstore.service.BookService;

@RestController
@RequestMapping("/api/books")

public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@GetMapping
	
	public List <BookEntity> fetchAllBooks()
	{
	    return	bookService.getAllBooks();
	}
	
	@GetMapping("/{id}")
	
	public BookEntity GetBookById(@PathVariable Long id)
	{
		return bookService.fetchBookById(id);
	}
	
	@PostMapping
	
	 public BookEntity insertBook (@RequestBody BookEntity bookEntity)
	 
   {
		return bookService.AddNewBook(bookEntity);
   }
	 @PutMapping("/{id}")
	 
	    public BookEntity updateBook(@PathVariable Long id,
	                                 @RequestBody BookEntity bookEntity) {
	        return bookService.updateBookById(id, bookEntity);
	    }
	 @DeleteMapping("/{id}")
	  
	 public void deleteBookById( @PathVariable Long id)
	 {
		 bookService.deleteBookById(id);
	 }
	 
	 @GetMapping("/page")
	 public Page<BookEntity> getBooks(
	         @RequestParam(defaultValue = "0")
	         int page,

	         @RequestParam(defaultValue = "5")
	         int size) {

	     return bookService.getBooks(
	             page,
	             size);
	 }
	 
	 @GetMapping("/search/title")
	 public List<BookEntity> searchByTitle(
	         @RequestParam String title) {

	     return bookService.searchByTitle(title);
	 }

	 @GetMapping("/search/author")
	 public List<BookEntity> searchByAuthor(
	         @RequestParam String author) {

	     return bookService.searchByAuthor(author);
	 }
}

