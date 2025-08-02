package com.codeWithharry.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codeWithharry.entities.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByVerificationToken(String token);
    Optional<User> findByEmail(String email);
}
