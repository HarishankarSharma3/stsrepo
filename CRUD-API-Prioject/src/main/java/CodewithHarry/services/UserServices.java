package CodewithHarry.services;

import java.util.List;

import CodewithHarry.entitiy.User;
public interface UserServices {

    User createUser(User user);

    User updateUser(User user, Integer userId);

    User getUserById(Integer userId);
    
    User getUserByEmail(String emailId);

    List<User> getAllUsers();

    User  deleteUser(Integer userId);

    User loginUser(String emailId, String password);
}
