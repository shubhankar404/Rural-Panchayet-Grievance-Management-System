package com.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


//import org.springframework.stereotype.Repository;
import com.entity.user.User;


public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByMobile(String mobile);
    Optional<User>findByEmail(String email);
    Optional<User>findById(Long id);
}
