package com.learningspring.library_management_system.repo;

import com.learningspring.library_management_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {

    User findByUsername(String username);
    boolean existsByUsername(String username);
}
