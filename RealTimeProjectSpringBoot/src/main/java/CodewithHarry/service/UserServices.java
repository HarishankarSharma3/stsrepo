package CodewithHarry.service;

import java.util.List;

import CodewithHarry.entitie.User;
import jakarta.mail.MessagingException;

public interface UserServices {

	User createUser(User user) throws Exception;
	
	User updateUser(User user,Integer userId);
	
	User getUser(Integer userId);
	
	List<User> getAllUsers();
	
	void deleteUser(Integer userId);
	
    User loginUser(String username, String password);
    
    // Email verification methods
    boolean verifyEmail(String token);
   
    void resendVerificationEmail(String emailId) throws MessagingException;
}
