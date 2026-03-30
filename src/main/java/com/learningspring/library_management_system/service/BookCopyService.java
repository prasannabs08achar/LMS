package com.learningspring.library_management_system.service;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import com.learningspring.library_management_system.model.User;
import com.learningspring.library_management_system.repo.BookCopyRepo;
import com.learningspring.library_management_system.repo.BookRepo;
import com.learningspring.library_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookCopyService {
    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private BookCopyRepo bookCopyRepo;

    @Autowired
    private UserRepo userRepo;

    public BookCopy addCopy(BookCopy bookCopy) {

//        System.out.println(bookCopy);
        if (bookCopy.getBook() == null || bookCopy.getBook().getBookid() == null) {
            throw new RuntimeException("Book ID is required");
        }
        Integer bookId = bookCopy.getBook().getBookid();
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book Not found"));
        Integer lastCopyNumber = bookCopyRepo.findMaxCopyNumber(bookId);
        if (lastCopyNumber == null) {
            lastCopyNumber = 0;
        }

        bookCopy.setCopyNumber(lastCopyNumber + 1);
        bookCopy.setBook(book);
        if (bookCopy.getStatus() == null) {
            bookCopy.setStatus("AVAILABLE");
        }
        if (!"ISSUED".equalsIgnoreCase(bookCopy.getStatus())) {
            bookCopy.setUser(null);
        }
//        System.out.println(bookCopy);
        return bookCopyRepo.save(bookCopy);
    }


    public BookCopy issueBook(BookCopy bookCopy) {
        if (bookCopy.getBook() == null || bookCopy.getBook().getBookid() == null) {
            throw new RuntimeException("Book ID is required");
        }
        if (bookCopy.getUser() == null || bookCopy.getUser().getMemberId() == null) {
            throw new RuntimeException("User ID is required");
        }
        Integer bookId = bookCopy.getBook().getBookid();
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book Not found"));

        Integer userId=bookCopy.getUser().getMemberId();
        User user= userRepo.findById(userId)
                .orElseThrow(()->new RuntimeException("User Not found"));
        BookCopy copy = bookCopyRepo
                .findFirstByBookAndStatus(book, "AVAILABLE")
                .orElseThrow(() -> new RuntimeException("No available copies"));

        copy.setUser(user);
        copy.setStatus("ISSUED");

        return bookCopyRepo.save(copy);
    }
}