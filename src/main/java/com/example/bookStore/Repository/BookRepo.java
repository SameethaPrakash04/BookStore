package com.example.bookStore.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookStore.Model.Book;

public interface BookRepo extends JpaRepository<Book, String>{
    List<Book> findByAuthor(String author);
    
    List<Book> findByOffer(String offer);
    
    List<Book> findByPrice(float price);
    
}
