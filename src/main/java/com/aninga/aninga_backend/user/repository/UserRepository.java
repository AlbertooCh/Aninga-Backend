package com.aninga.aninga_backend.user.repository;

import com.aninga.aninga_backend.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    /*
    @Where (clause = "is_deleted = false")
    Optional<User> findAll();
     */
}
