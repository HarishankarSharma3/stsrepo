package CodewithHarry;

import java.util.List;

public interface UserServices {
	
	User insertUser(User user);
	
	User upadateUser(User user ,Integer userId);
	
	User getSingleUser(Integer userId);
	
	void getDeleteUser(Integer userId);
      List<User> getAllUser();

}
