package com.learningspring.library_management_system.service;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    private BookRepo bookRepo;
    public Book saveBook(Book book) {
        if(book.getBookName()==null || book.getAuthor()==null || book.getPublisher()==null ||book.getIsbnNo()==null){
            throw new RuntimeException("All details of the book are not entered");
        }
        return bookRepo.save(book);

    }
}
