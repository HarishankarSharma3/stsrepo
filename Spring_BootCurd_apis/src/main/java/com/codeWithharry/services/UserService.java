package com.codeWithharry.services;

import java.util.List;
import com.codeWithharry.entites.User;

public interface UserService {

	User createUser(User user);

	User updateUser(User user, Integer userId);

	User getUserById(Integer userId);

	List<User> getAllUsers();

	void deleteUser(Integer userId);

}
