package com.example.bookStore.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bookStore.Model.Book;
import com.example.bookStore.Repository.BookRepo;


@Service
public class BookStoreServiceImpl implements BookStoreService{
	   @Autowired
       BookRepo bookRepo;

	   @Override
	   public List<Book> getAllBook(){
		 return bookRepo.findAll();
	   }

	   @Override
	   public Optional<Book> getBook(String id) {
		 return bookRepo.findById(id);
	   }

	   @Override
	   public Book addBook(Book book) {
		
		return bookRepo.save(book);
	   }

	   @Override
	   public void deleteBook(String id) {
		// TODO Auto-generated method stub
		   bookRepo.deleteById(id);
	   }

	   @Override
	   public List<Book> getAllBook(String offer) {
		
		return bookRepo.findByOffer(offer);
	   }

	   @Override
	   public List<Book> getAllBookBasedOnAuthor(String author) {
		// TODO Auto-generated method stub
		return bookRepo.findByAuthor(author);
	   }	   
	   
}
