package CodewithHarry.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.User;
import CodewithHarry.service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {
	@Autowired
	private UserService userService;

	@PostMapping("/register")
	public ResponseEntity<User> register(@RequestBody User user){
	return ResponseEntity.ok(userService.registerUser(user));
	}

	@PostMapping("/login")
	public ResponseEntity<User> login(@RequestBody Map<String, String> body)
	{
	    String email = body.get("email");
	    String password = body.get("password");
	    return ResponseEntity.ok(userService.login(email, password));
	}
	
	
	
}
