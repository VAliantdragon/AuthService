package com.hdfclife.auth_service.auth_service.repository;


import com.hdfclife.auth_service.auth_service.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {
    Optional<UserDetails> findByUser_Id(Long id);
}

