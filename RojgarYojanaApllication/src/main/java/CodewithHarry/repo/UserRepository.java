package CodewithHarry.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entities.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}

