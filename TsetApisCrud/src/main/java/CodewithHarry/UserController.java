package CodewithHarry;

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

@RestController
@RequestMapping("/api/user")
public class UserController {
	@Autowired
	private UserServices userServices;
	
	//insert
	@PostMapping("/")
	public ResponseEntity<User> insertUserData(@RequestBody User user)
	{
		User insertUsers = this.userServices.insertUser(user);
		
		return new ResponseEntity<>(insertUsers,HttpStatus.CREATED);
		
	}
	//update
	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUserDetails(@RequestBody User user, @PathVariable("userId") Integer userId)
	{
		User upadateUser = this.userServices.upadateUser(user, userId);
		return new ResponseEntity<>(upadateUser,HttpStatus.OK);
		
		
	}
	
	
	//delete
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<User> deleteUser(@PathVariable Integer userId)
	{
		this.userServices.getDeleteUser(userId);
		
		return new ResponseEntity<User>(HttpStatus.OK);
		
		
		
	}
	
	//get
	@GetMapping("/{userId}")
	public ResponseEntity<User> getSingleUserr(@PathVariable Integer userId)
	{
		User singleUser = this.userServices.getSingleUser(userId);
		return new ResponseEntity<User>(singleUser,HttpStatus.OK);
		
	}
	//getAll
	@GetMapping("/")
	public ResponseEntity<List<User>> getAllUser(){
		List<User> allUser = this.userServices.getAllUser();
		
		return new ResponseEntity<List<User>>(allUser,HttpStatus.OK);
		
		
	}

}
