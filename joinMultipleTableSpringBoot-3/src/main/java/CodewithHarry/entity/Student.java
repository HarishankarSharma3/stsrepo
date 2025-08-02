package CodewithHarry.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "jpa_student")
public class Student {
	@Id
	private int student_id;
	
	private String student_name;
	
	private String about;

}
