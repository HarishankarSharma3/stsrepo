package CodewithHarry;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServicesImpl implements UserServices{

	@Autowired
	private UserRepo userRepo;
	
	@Override
	public User insertUser(User user) {
		User savedUser = this.userRepo.save(user);
		return savedUser;
	}

	@Override
	public User upadateUser(User user, Integer userId) {
		 User us = userRepo.findById(userId)
	.orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
  us.setUserName(user.getUserName());
  us.setCity(user.getCity());
  us.setContacts(user.getContacts());
  User updatedUser = this.userRepo.save(us);
		return updatedUser;
	}

	@Override
	public User getSingleUser(Integer userId) {
		User getUsr = this.userRepo.findById(userId).orElseThrow(()-> new RuntimeException("UserId not found"+userId));
		return getUsr;
	}

	@Override
	public void getDeleteUser(Integer userId) {
		User deletedUsr = this.userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User id not found"+userId));
	 this.userRepo.delete(deletedUsr);
	}

	@Override
	public List<User> getAllUser() {
		List<User> userss = this.userRepo.findAll();
		return userss;
	}

}
