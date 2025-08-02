package com.codeWithharry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.codeWithharry.entites.User;
import com.codeWithharry.exception.ResourceNotFoundException;
import com.codeWithharry.services.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/apis/userss")
public class UserController {

	 @Autowired
		private UserService userService;
	 
	 
	 //post create
	 
	 @PostMapping("/")
		public ResponseEntity<User> createUser(@Valid  @RequestBody User user) {
			User createdUser = this.userService.createUser(user);
			return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
		}
	 
	 
	// put -update user

		@PutMapping("/{userId}")
		public ResponseEntity<User> updateUser(@Valid @RequestBody User user, @PathVariable("userId") Integer uid)
		{
			User updatedUser = this.userService.updateUser(user, uid);
			return new ResponseEntity<>(updatedUser,HttpStatus.OK);
		}
		// delete user
		@DeleteMapping("/{userId}")
		public ResponseEntity<User> deleteUser(@PathVariable Integer userId)
		{
			this.userService.deleteUser(userId);
			return new ResponseEntity<User>(HttpStatus.OK );
		}

		// get user
		@GetMapping("/")
		public ResponseEntity<List<User>> getAllUser()
		{
			return new ResponseEntity<List<User>>((this.userService.getAllUsers()),HttpStatus.OK);
		}
		
		@GetMapping("/{userId}")
		public ResponseEntity<User>getSingleUser(@PathVariable Integer userId)
		{
			return new ResponseEntity<User>((this.userService.getUserById(userId)),HttpStatus.OK);
			}
		
		
		
	 
	 
	 
	 
	 
}
