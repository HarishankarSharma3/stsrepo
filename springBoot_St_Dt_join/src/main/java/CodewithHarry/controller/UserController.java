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

import CodewithHarry.entities.User;
import CodewithHarry.service.UserService;

@RestController
@RequestMapping("/user/register")
public class UserController {

	@Autowired
	private UserService service;
	//create
	
	@PostMapping("/")
	public ResponseEntity<User> RegisterUser(@RequestBody User user){
		User createdUser = service.createUser(user);
		return new ResponseEntity<User>(createdUser,HttpStatus.CREATED);
		
	}
	//update User
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUser(
			@RequestBody User user,
			@PathVariable Integer userId){
	       User updateUser = service.updateUser(user, userId);
		return new ResponseEntity<User>(updateUser,HttpStatus.OK);
		
		
	}
	//get
	@GetMapping("/{userId}")
	public ResponseEntity<User> getSingleUser(@PathVariable Integer userId){
		User singleUser = service.getSingleUser(userId);
		return new ResponseEntity<User>(singleUser,HttpStatus.OK);
		}
	
	//get all
	@GetMapping("/")
	public ResponseEntity<List<User>> getAllUsersss(){
		List<User> allUser = service.getAllUser();
		return new ResponseEntity<List<User>>(allUser,HttpStatus.OK);
		
		
	}
	@DeleteMapping("/{userId}")
	public  void deleteUser(@PathVariable Integer userId) {
		service.deleteUser(userId);
	}
}
