package CodewithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entities.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
