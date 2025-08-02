package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import CodewithHarry.entities.User;
import CodewithHarry.exception.ResourceNotFoundException;
import CodewithHarry.repo.UserRepo;
import CodewithHarry.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo repo;
	
	@Override
	public User createUser(User user) {
		return repo.save(user);
	}

	@Override
	public User updateUser(User user, Integer userId) {
		User us = repo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("UserId not Found "+ userId));
		us.setName(user.getName());
		us.setPhone(user.getPhone());
		us.setEmailId(user.getEmailId());
		us.setPassword(user.getPassword());
		us.setAddress(user.getAddress());
		us.setQulification(user.getQulification());
		User updatedUser = repo.save(us);
		return updatedUser;
	}

	@Override
	public User getSingleUser(Integer userId) {
		User getUser = repo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User Id Not Found"+userId));
		return getUser;
	}

	@Override
	public List<User> getAllUser() {
		List<User> allUsers = repo.findAll();
		return allUsers;
	}

	@Override
	public void deleteUser(Integer userId) {
		User deleteUser = repo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User Id not found"+ userId));
	     repo.delete(deleteUser);
	}

}
