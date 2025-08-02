package CodewithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entitiy.User;
import CodewithHarry.repo.UserRepo;
import CodewithHarry.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	
	@Autowired
	private UserRepo userRepo;
	
	@Override
	public User createUser(User user) {
		User createdUser = this.userRepo.save(user);
		return createdUser;
	}

	@Override
	public User userUpadte(User user, Integer userId) {
		User userUpdate = this.userRepo.findById(userId).orElseThrow(()->new RuntimeException("User not found with id: " + userId));
		userUpdate.setName(user.getName());
		userUpdate.setAdd(user.getAdd());
		userUpdate.setPhone(user.getPhone());
		User savedd = this.userRepo.save(userUpdate);
		
		return savedd;
	}

	@Override
	public User getSingleUser(Integer userId) {
		User userrr = this.userRepo.findById(userId).orElseThrow(()-> new RuntimeException ("user  id not found"+ userId));
		return userrr;
	}

	

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(Integer userId) {
		// TODO Auto-generated method stub
		
	}

	


}
