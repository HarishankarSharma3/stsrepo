package CodewithHarry.entitie;

import lombok.Data;

@Data
public class LoginResponse {

	 private Integer userId;
     private String username;
     private String fullName;
     private String emailId;
     private String message;
     private String status;
}
