package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.User;

public interface UserRepository  extends JpaRepository<User, Long>{

	User findByEmail(String email);
}
