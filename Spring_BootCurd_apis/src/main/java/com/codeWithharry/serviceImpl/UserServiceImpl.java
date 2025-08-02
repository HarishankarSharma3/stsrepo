package com.codeWithharry.serviceImpl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.entites.User;
import com.codeWithharry.exception.ResourceNotFoundException;
import com.codeWithharry.repo.UserRepo;
import com.codeWithharry.services.UserService;

@Service
public class UserServiceImpl implements UserService {
  
	@Autowired
	private UserRepo userRepo;
	
	
	@Override
	public User createUser(User user) {

		User savedUser = this.userRepo.save(user);
		return savedUser;
	}

	@Override
	public User updateUser(User user, Integer userId) {
	 User userss= this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "user id", userId));
	 userss.setName(user.getName());
	 userss.setPhone(user.getPhone());
	 userss.setEmail(user.getEmail());
	 userss.setPassWord(user.getPassWord());
	User updatedUser = this.userRepo.save(userss);
	 return updatedUser;
	}

	@Override
	public User getUserById(Integer userId) {
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));

		return user;
	}

	@Override
	public List<User> getAllUsers() {
		
		return this.userRepo.findAll();
	}

	@Override
	public void deleteUser(Integer userId) {
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
		this.userRepo.delete(user);

		
	}

}
