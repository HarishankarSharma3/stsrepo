package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
