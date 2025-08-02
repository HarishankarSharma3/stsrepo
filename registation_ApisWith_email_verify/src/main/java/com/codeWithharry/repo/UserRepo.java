package com.codeWithharry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeWithharry.entitie.User;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}