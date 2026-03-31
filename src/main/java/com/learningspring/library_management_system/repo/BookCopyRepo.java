package com.learningspring.library_management_system.repo;

import com.learningspring.library_management_system.model.Book;
import com.learningspring.library_management_system.model.BookCopy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface BookCopyRepo extends JpaRepository<BookCopy,Integer> {
    @Query("SELECT MAX(b.copyNumber) FROM BookCopy b WHERE b.book.bookid = :bookId")
    Integer findMaxCopyNumber(Integer bookId);

    Optional<BookCopy> findFirstByBookAndStatus(Book book, String available);





    List<BookCopy> findAllByBook_Bookid(Integer bookid);


    boolean existsByBook_BookidAndStatus(Integer bookid, String available);
}
