package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.exception.ResourceNotFoundException;

import CodewithHarry.entity.User;
import CodewithHarry.repo.UserRepo;
import CodewithHarry.service.UserServices;

@Service
public class UserServiceImpl  implements UserServices{

	@Autowired
	private UserRepo userRepo;
	@Override
	public User createUser(User user) {
		User savedUser = this.userRepo.save(user);
		return savedUser;
	}

	@Override
	public User updateUser(User user, Integer userId) {
		User us = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "userId", userId));
		us.setUserName(user.getUserName());
		us.setUserAdd(user.getUserAdd());
		us.setUserPhone(user.getUserPhone());
		us.setUserEducation(user.getUserEducation());
		us.setAbout(user.getAbout());
		User updateUser = this.userRepo.save(us);
		
		return updateUser;
	}

	@Override
	public User getUserById(Integer userId) {
		User getuser = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "uid", userId));
		return getuser;
	}

	@Override
	public List<User> getAllUsers() {
		List<User> getallUsers = this.userRepo.findAll();
		return getallUsers;
	}

	@Override
	public void deleteUser(Integer userId) {
		User deletedUser = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "Id", userId));
		this.userRepo.delete(deletedUser);
	}

}
