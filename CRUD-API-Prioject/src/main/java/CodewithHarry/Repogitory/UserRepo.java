package CodewithHarry.Repogitory;



import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entitiy.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	 User findByEmailId(String emailId);
}
