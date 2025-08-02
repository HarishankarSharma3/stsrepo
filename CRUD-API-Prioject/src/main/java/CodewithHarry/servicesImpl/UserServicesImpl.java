package CodewithHarry.servicesImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.exception.ResourceNotFoundException;

import CodewithHarry.Repogitory.UserRepo;
import CodewithHarry.entitiy.User;
import CodewithHarry.services.UserServices;

@Service
public class UserServicesImpl implements UserServices {

	@Autowired
	private UserRepo userRepo;

	@Override
	public User createUser(User user) {
		User savedUser = this.userRepo.save(user);
		return savedUser;
	}

	@Override
	public User updateUser(User user, Integer userId) {
		User us = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "user id", userId));
		us.setName(user.getName());
		us.setPhone(user.getPhone());
		us.setEmailId(user.getEmailId());
		us.setPassword(user.getPassword());
		us.setAddress(user.getAddress());
		us.setJobTitle(user.getJobTitle());
		us.setAbout(user.getAbout());
		User updatedUser = this.userRepo.save(us);
		return updatedUser;
	}

	@Override
	public User getUserById(Integer userId) {
		User u = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "uid", userId));
		return u;
	}

	@Override
	public List<User> getAllUsers() {

		return this.userRepo.findAll();
	}

	@Override
	public User deleteUser(Integer userId) {

		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
		this.userRepo.delete(user);
		return user;

	}

	@Override
	public User loginUser(String emailId, String password) {
	    User user = userRepo.findByEmailId(emailId);
	    if (user == null || !user.getPassword().equals(password)) {
	        throw new RuntimeException("Invalid email or password");
	    }
	    return user;
	}

	   @Override
	    public User getUserByEmail(String emailId) {
	        User user = this.userRepo.findByEmailId(emailId);
	        if (user == null) {
	            throw new ResourceNotFoundException("User", "email", emailId);
	        }
	        return user;
	    }
}
