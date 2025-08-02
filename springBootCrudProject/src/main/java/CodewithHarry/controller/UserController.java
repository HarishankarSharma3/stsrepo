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

import CodewithHarry.entity.User;
import CodewithHarry.service.UserServices;

@RestController
@RequestMapping("/apis/users")
public class UserController {
	
	@Autowired
	private UserServices userServices;
	
	//Insert
	@PostMapping("/")
	public ResponseEntity<User> createUser(@RequestBody User user){
		User createdUser = this.userServices.createUser(user);
		
		return new ResponseEntity<>(createdUser,HttpStatus.CREATED);
		
		
		
	}
	//update
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable("userId") Integer uid) {
		User updatedUser = this.userServices.updateUser(user, uid);
		return new ResponseEntity<>(updatedUser, HttpStatus.OK);
	}
	
	
	//delete
	@DeleteMapping("/{userId}")
	public ResponseEntity<User> deleteUser(@PathVariable Integer userId)
	{
		this.userServices.deleteUser(userId);
		return new ResponseEntity<User>(HttpStatus.OK);
		
		
	}
	//get single user
	@GetMapping("/{userId}")
	public ResponseEntity<User> getSingleUser(@PathVariable Integer userId){
		return new ResponseEntity<User>((this.userServices.getUserById(userId)),HttpStatus.OK);
		
		
	}
	@GetMapping("/")
	public  ResponseEntity<List<User>> getUsers(){
		return new ResponseEntity<List<User>>((this.userServices.getAllUsers()),HttpStatus.OK);
		
	}

}
