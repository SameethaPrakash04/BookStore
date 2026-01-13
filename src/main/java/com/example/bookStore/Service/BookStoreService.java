package com.example.bookStore.Service;

import java.util.List;
import java.util.Optional;

import com.example.bookStore.Model.Book;

public interface BookStoreService {
     List<Book> getAllBook();
     List<Book> getAllBook(String offer);
     List<Book> getAllBookBasedOnAuthor(String author);
    
     Optional<Book> getBook(String id);
     Book addBook(Book book);
     void deleteBook(String id);
}
