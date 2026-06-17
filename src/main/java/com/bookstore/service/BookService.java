package com.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bookstore.entity.BookEntity;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class BookService {
	@Autowired
	private BookRepository bookRepository;
	
	public List <BookEntity> getAllBooks()
	{
	   return bookRepository.findAll();
	}
	
	public BookEntity fetchBookById(Long id)
	{
       return bookRepository.findById(id)
    		   .orElseThrow(() ->
       new ResourceNotFoundException(
               "Book not found with id : " + id));
    		  
	}
	
	public BookEntity AddNewBook(BookEntity bookEntity)
	{
		return bookRepository.save(bookEntity);
	}

	    // Update book
	    public BookEntity updateBookById(Long id, BookEntity updatedBook) {

	        BookEntity existingBook = bookRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));

	        existingBook.setTittle(updatedBook.getTittle());
	        existingBook.setAuthor(updatedBook.getAuthor());
	        existingBook.setDescription(updatedBook.getDescription());
	        existingBook.setGenre(updatedBook.getGenre());
	        existingBook.setIsbn(updatedBook.getIsbn());
	        existingBook.setImageurl(updatedBook.getImageurl());
	        existingBook.setStockquantity(updatedBook.getStockquantity());
	        existingBook.setPrice(updatedBook.getPrice());

	        return bookRepository.save(existingBook);
	        
     }
	    
	    public void deleteBookById(Long id)
	    {
	    	bookRepository.deleteById(id);
	    }
	    public Page<BookEntity> getBooks(
	            int page,
	            int size) {

	        Pageable pageable =
	                PageRequest.of(page, size);

	        return bookRepository.findAll(pageable);
	    }
	    public List<BookEntity> searchByTitle(String tittle) {
	        return bookRepository
	                .findByTittleContainingIgnoreCase(tittle);
	    }

	    public List<BookEntity> searchByAuthor(String author) {
	        return bookRepository
	                .findByAuthorContainingIgnoreCase(author);
	    }

}