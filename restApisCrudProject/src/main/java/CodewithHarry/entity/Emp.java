package CodewithHarry.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table
public class Emp {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
   private Integer empId;;
  
  
   private String name;
   private String emailId;
   private String password;
  
   private String contactNumber;
   private String address;
  
   private String jobTitle;
   private String about;

}
