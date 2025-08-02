package CodewithHarry.service;

import java.util.List;

import CodewithHarry.entity.User;

public interface UserServices {

	User createUser(User user);

	User updateUser(User user, Integer userId);

	User getUserById(Integer userId);

	List<User> getAllUsers();

	void deleteUser(Integer userId);
}
