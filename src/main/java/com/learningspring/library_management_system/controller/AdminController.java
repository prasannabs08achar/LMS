package com.learningspring.library_management_system.controller;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import com.learningspring.library_management_system.service.BookCopyService;
import com.learningspring.library_management_system.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping("book")
    public ResponseEntity<?>updateBookDetails(@RequestBody Book book){
        Book updatedBook=bookService.updateBook(book);
        return new ResponseEntity<>(updatedBook,HttpStatus.OK);

    }

    @DeleteMapping("book/{bookid}")
    public ResponseEntity<?> deleteBookDetails(@PathVariable  Integer bookid){
        Book deletedBook=bookService.deleteBook(bookid);
        return new ResponseEntity<>(deletedBook,HttpStatus.OK);
    }

    @GetMapping("books")
    public ResponseEntity<?>getAllBooks(){
        List<Book>allBooks=bookService.getAllBooks();
        return new ResponseEntity<>(allBooks,HttpStatus.OK);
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
