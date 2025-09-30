package com.hdfclife.auth_service.auth_service.repository; // Use your package

import com.hdfclife.auth_service.auth_service.model.User; // Import the User entity
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJPARepository extends JpaRepository<User, Long> {
    // Spring Data JPA will automatically create the implementation for this method
    // that runs the query: "SELECT * FROM "user" WHERE username = ?"
    Optional<User> findByUsername(String username);
}