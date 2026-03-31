package com.learningspring.library_management_system.controller;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import com.learningspring.library_management_system.repo.BookRepo;
import com.learningspring.library_management_system.service.BookCopyService;
import com.learningspring.library_management_system.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MemberController {
    @Autowired
    private BookService bookService;

    @Autowired
    private BookCopyService bookCopyService;

    @GetMapping("member/book")
    public ResponseEntity<?>viewAllBooks(){
        List<Book>books=bookService.findAll();
        return new ResponseEntity<>(books, HttpStatus.OK);

    }

    @GetMapping("copy/{bookid}")
    public ResponseEntity<?>findCopiesAvailable(@PathVariable Integer bookid){
        boolean val=bookCopyService.findCopyAvilable(bookid);
        return new ResponseEntity<>(val,HttpStatus.OK);

    }
    @PostMapping("member/book/{bookid}/{memberId}")
    public ResponseEntity<?>barrowBook(@PathVariable Integer bookid,@PathVariable Integer memberId){
        BookCopy copy=bookCopyService.barrowBook(bookid,memberId);
        return new ResponseEntity<>(copy,HttpStatus.OK);

    }


}
