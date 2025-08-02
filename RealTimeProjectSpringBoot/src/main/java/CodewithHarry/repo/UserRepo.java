package CodewithHarry.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import CodewithHarry.entitie.User;

public interface UserRepo extends JpaRepository<User, Integer> {

	 // Method to find user by username for login
    Optional<User> findByUsername(String username);
    
    Optional<User> findByUsernameAndPassword(String username, String password);
    
    // Method to find user by email
    Optional<User> findByEmailId(String emailId);
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Check if email exists
    boolean existsByEmailId(String emailId);
    
    // Find enabled users only for login
    Optional<User> findByUsernameAndAccountEnabledTrue(String username);
}
