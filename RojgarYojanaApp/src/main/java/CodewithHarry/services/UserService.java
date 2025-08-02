package CodewithHarry.services;

import java.util.List;

import CodewithHarry.entities.User;

public interface UserService {

	// Crud operaion

	User createUser(User user);
    User updateUser(User user, Integer userId);
    void deleteUser(Integer userId);
    User getsingleUser(Integer userId);
    List<User> getAllUsers();
    User registerUser(User user);
    User getUserByEmail(String email);
}
