package com.learningspring.library_management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookid;
    private String bookName;
    private String author;
    private String publisher;
    @Column(unique = true)
    private String isbnNo;
    @OneToMany(mappedBy = "book")
    private List<BookCopy>bookCopies;
}
