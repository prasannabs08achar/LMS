package com.learningspring.library_management_system.service;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import com.learningspring.library_management_system.repo.BookCopyRepo;
import com.learningspring.library_management_system.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepo bookRepo;
    @Autowired
    private BookCopyRepo bookCopyRepo;
    public Book saveBook(Book book) {
        if(book.getBookName()==null || book.getAuthor()==null || book.getPublisher()==null ||book.getIsbnNo()==null){
            throw new RuntimeException("All details of the book are not entered");
        }
        return bookRepo.save(book);

    }

    public Book updateBook(Book book) {
        if(book.getBookid()==null){
            throw new RuntimeException("Book Details should required");

        }
        Book dbBook=bookRepo.findById(book.getBookid())
                .orElseThrow(()->new RuntimeException("Book Not found"));

        if (book.getBookName() != null) {
            dbBook.setBookName(book.getBookName());
        }
        if (book.getAuthor() != null) {
            dbBook.setAuthor(book.getAuthor());
        }
        if (book.getPublisher() != null) {
            dbBook.setPublisher(book.getPublisher());
        }
        if (bookRepo.existsByIsbnNo(book.getIsbnNo())) {
            throw new RuntimeException("ISBN already exists");
        }
        return  bookRepo.save(dbBook);
    }

    public Book deleteBook(Integer bookid) {
        if(bookid==null){
            throw new RuntimeException("Book Id is required to delete the book");
        }
        Book book=bookRepo.findById(bookid)
                .orElseThrow(()->new RuntimeException("Book Id not present in the database"));
        List<BookCopy>copies=bookCopyRepo.findAllByBook_Bookid(book.getBookid());
        if(!copies.isEmpty()){
            bookCopyRepo.deleteAll(copies);
        }

        bookRepo.delete(book);
        return book;


    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public List<Book> findAll() {
        return bookRepo.findAll();
    }
}
