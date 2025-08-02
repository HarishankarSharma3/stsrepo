package CodewithHarry.entitie;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user_reg")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    
    @Column(name="Full_name", length = 50, nullable = false)
    @NotBlank(message = "Full name is required")
    private String fullName;
    
    @Column(name = "Email_Id", nullable = false, unique = true)
    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email is required")
    private String emailId;
    
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
    private String username;
    
    @Column(name="password", length = 100, nullable = false)
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    @Column(name="contact_Number", length = 15)
    private String contact;
    
    private String address;
    private String city;
    private String qulification;
    
    // Email verification fields
    @Column(name = "email_verified", nullable = false)
    private boolean emailVerified = false;
    
    @Column(name = "account_enabled", nullable = false)
    private boolean accountEnabled = false;
    
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    
    @Column(name = "last_login")
    private LocalDateTime lastLogin;
}