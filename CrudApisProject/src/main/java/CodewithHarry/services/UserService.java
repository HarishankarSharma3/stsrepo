package CodewithHarry.services;

import java.util.List;

import CodewithHarry.entitiy.User;

public interface UserService {
	
	User createUser(User user);
	
	User userUpadte(User user ,Integer userId);
	
	User getSingleUser(Integer userId);
	
	void deleteUser(Integer userId);
	
    List<User> getAllUsers();
	

}
