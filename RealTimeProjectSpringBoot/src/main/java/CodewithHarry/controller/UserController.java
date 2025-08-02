package CodewithHarry.controller;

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

import CodewithHarry.entitie.LoginResponse;
import CodewithHarry.entitie.User;
import CodewithHarry.service.UserServices;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user/register")
public class UserController {
	
	@Autowired
	private UserServices service;
	
// post create
	@PostMapping("/")
	public ResponseEntity<?> regUser(@Valid @RequestBody User user) throws Exception {
		try {
			User createdUser = service.createUser(user);
			
			// Create response without password
			LoginResponse response = new LoginResponse();
			response.setUserId(createdUser.getUserId());
			response.setUsername(createdUser.getUsername());
			response.setFullName(createdUser.getFullName());
			response.setEmailId(createdUser.getEmailId());
			response.setMessage("Registration successful! Please check your email to verify your account.");
			response.setStatus("success");
			
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} catch (MessagingException e) {
			LoginResponse errorResponse = new LoginResponse();
			errorResponse.setMessage("Registration successful but failed to send verification email. Please request a new verification email.");
			errorResponse.setStatus("warning");
			
			return new ResponseEntity<>(errorResponse,HttpStatus.CREATED);
		}}
	//put update 
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUser(
			@RequestBody User user,
			@PathVariable Integer userId
			){
		User updatedUser = service.updateUser(user, userId);
		return new ResponseEntity<User>(updatedUser,HttpStatus.OK);
	}
//get single user
	@GetMapping("/{userId}")
	public ResponseEntity<User> getUser(@PathVariable Integer userId){
		 User getUserr = service.getUser(userId);
		return new ResponseEntity<User>(getUserr,HttpStatus.OK);
		}
	//get all User
	@GetMapping("/")
	public ResponseEntity<List<User>> getAllUsers(){
		List<User> allUsers = service.getAllUsers();
		return new ResponseEntity<List<User>>(allUsers,HttpStatus.OK);
		
	}
	
	//delete User
	@DeleteMapping("/{userId}")
	public ResponseEntity<User> getDeleteUser(
			@PathVariable Integer userId){
		  service.deleteUser(userId);
		return new ResponseEntity<User>(HttpStatus.OK);
		
	}
	
}
