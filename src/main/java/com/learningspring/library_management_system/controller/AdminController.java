package com.learningspring.library_management_system.controller;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import com.learningspring.library_management_system.service.BookCopyService;
import com.learningspring.library_management_system.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
    @Autowired
    private BookService bookService;
    @Autowired
    private BookCopyService bookCopyService;

    @PostMapping("book")
    public ResponseEntity<?> addBookDetails(@RequestBody Book book){
        Book savedBook=bookService.saveBook(book);
        return new ResponseEntity<>(savedBook, HttpStatus.OK);
    }

    @PostMapping("book-copy")
    public ResponseEntity<?> addBookCopies(@RequestBody BookCopy bookCopy){
            BookCopy saveBookCopy=bookCopyService.addCopy(bookCopy);
            return new ResponseEntity<>(saveBookCopy,HttpStatus.OK);
    }
    @PutMapping("book-copy")
    public ResponseEntity<?>issueBook(@RequestBody BookCopy bookCopy){
        System.out.println(bookCopy);
        BookCopy issuedBook=bookCopyService.issueBook(bookCopy);
        return  new ResponseEntity<>(issuedBook,HttpStatus.OK);
    }
}
