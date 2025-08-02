package CodewithHarry.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entitie.User;
import CodewithHarry.exception.ResourceNotFoundException;
import CodewithHarry.repo.UserRepo;
import CodewithHarry.service.UserServices;
import jakarta.mail.MessagingException;
@Service
public class UserServiceImpl implements UserServices {

	@Autowired
	private UserRepo repo;
	
	 @Autowired
	    private EmailVerificationService emailVerificationService;
	  @Override
	    public User createUser(User user) throws Exception {
	        // Check if username already exists
	        if (repo.existsByUsername(user.getUsername())) {
	            throw new RuntimeException("Username already exists: " + user.getUsername());
	        }
	        
	        // Check if email already exists
	        if (repo.existsByEmailId(user.getEmailId())) {
	            throw new RuntimeException("Email already exists: " + user.getEmailId());
	        }
	        
	        // Set default values
	        user.setCreatedDate(LocalDateTime.now());
	        user.setEmailVerified(false);
	        user.setAccountEnabled(false);
	        
	        // Save user
	        User savedUser = repo.save(user);
	        
	        // Send verification email
	        emailVerificationService.createVerificationToken(savedUser);
	        
	        return savedUser;
	    }

	@Override
	public User updateUser(User user, Integer userId) {
		User us = repo.findById(userId)
				.orElseThrow(()-> new ResourceNotFoundException("UserId Not Found"+ userId));
		us.setFullName(user.getFullName());
		us.setEmailId(user.getEmailId());
		us.setUsername(user.getUsername());
		us.setPassword(user.getPassword());
		us.setContact(user.getContact());
		us.setAddress(user.getAddress());
		us.setCity(user.getCity());
		us.setQulification(user.getQulification());
		User updatedUser = repo.save(us);
		
		return updatedUser;
	}

	@Override
	public User getUser(Integer userId) {
		User getuserr = repo.findById(userId)
				.orElseThrow(()-> new ResourceNotFoundException("User Id Not Found"+userId));
		return getuserr;
	}

	@Override
	public List<User> getAllUsers() {
	List<User> getAllUsersss = repo.findAll();
		return getAllUsersss;
	}

	@Override
	public void deleteUser(Integer userId) {
		User deleteUser = repo.findById(userId)
				.orElseThrow(()-> new ResourceNotFoundException("UserId Not Found"+userId ));
		repo.delete(deleteUser);
	}

	@Override
	public User loginUser(String username, String password) {
		User userrr = repo.findByUsernameAndPassword(username, password).orElseThrow(()-> new ResourceNotFoundException("Invalid username or password"));
		return userrr;
	}

	@Override
	public boolean verifyEmail(String token) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void resendVerificationEmail(String emailId) throws MessagingException {
		// TODO Auto-generated method stub
		
	}

}
