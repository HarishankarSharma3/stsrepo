package CodewithHarry.service;

import java.util.List;

import CodewithHarry.entities.User;

public interface UserService {

	User createUser(User user);
	
	User updateUser(User user,Integer userId);
	
	User getSingleUser(Integer userId);
	
	List<User> getAllUser();
	
	void deleteUser(Integer userId);
}
