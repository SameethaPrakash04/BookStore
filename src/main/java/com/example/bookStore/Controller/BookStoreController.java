package com.example.bookStore.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookStore.Model.Book;
import com.example.bookStore.Service.BookStoreService;

@RestController
@CrossOrigin(origins ="http://localhost:5173/")
public class BookStoreController {
	
	@Autowired
    private BookStoreService bookService;
	
	@GetMapping("/api/book")
	public List<Book> apiForGetAllBook(){
		return bookService.getAllBook();
	}
	
	@GetMapping("/api/book/{id}")
	public ResponseEntity<Book> apiForGetBook(@PathVariable("id") String id){
		Optional<Book> opt=bookService.getBook(id);
		if(opt.isPresent()){
			return ResponseEntity.ok().body(opt.get());
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/api/book/filter/")
	public List<Book> apiForGetAllBookBasedOnOffer(@RequestParam String offer){
		return bookService.getAllBook(offer);
	}
	
	@GetMapping("/api/book/filter/author")
	public List<Book> apiForGetAllBookBasedOnAuthor(@RequestParam String author){
		return bookService.getAllBookBasedOnAuthor(author);
	}

	@PostMapping("/api/book")
	public ResponseEntity<Book> apiForAddBook(@RequestBody Book book){
		Optional<Book> opt=bookService.getBook(book.getId());
		if(opt.isEmpty()) {
			Book addBook=bookService.addBook(book);
			return ResponseEntity.status(HttpStatus.CREATED).body(addBook);
		}
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}
	
	@PutMapping("/api/book/{id}")
	public ResponseEntity<Book> apiForUpdateBook(
	        @PathVariable String id,
	        @RequestBody Book book) {

	    Optional<Book> opt = bookService.getBook(id);

	    if (opt.isPresent()) {
	        book.setId(id); // IMPORTANT
	        Book updatedBook = bookService.addBook(book);
	        return ResponseEntity.ok(updatedBook);
	    }

	    return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/api/book/{id}")
	public ResponseEntity<Book> apiForDeleteBook(@PathVariable("id") String id){
		Optional<Book> opt=bookService.getBook(id);
		if(opt.isPresent()) {
			bookService.deleteBook(id);
			return ResponseEntity.ok().body(opt.get());
		}
		return ResponseEntity.notFound().build();
	}
	
	
	
}
