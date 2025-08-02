package com.codeWithharry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeWithharry.entites.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
