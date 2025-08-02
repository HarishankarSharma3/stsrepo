package com.codeWithharry.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeWithharry.blog.entities.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
