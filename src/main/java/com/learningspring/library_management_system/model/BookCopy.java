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
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int copyid;
    @ManyToOne
    @JoinColumn(name = "bookid")
    private Book book;
    private String status;

    @ManyToOne
    @JoinColumn(name ="memberId")
    private User user;
}
