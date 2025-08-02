package CodewithHarry.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "studentDetails")
public class Student {
	@Id 
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer student_Id;
	private String student_Name;
	private String student_Roll_No;
	private String student_Class;
	
	private String student_Phone;
	private String student_Email_id;
	private String Student_Password;
	private String student_City;
	private String student_Des;
	

}
