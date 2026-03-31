package com.learningspring.library_management_system.repo;

import com.learningspring.library_management_system.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book,Integer> {
    boolean existsByIsbnNo(String isbnNo);
}
