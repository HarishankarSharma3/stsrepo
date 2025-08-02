package CodewithHarry.entities;


import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="emp_registetion_details")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String registationId;
	@Column(name="emp_col_name")
	private String name;
	
	@Column(name="emp_col_gender")
	private String gender;
	
	@Column(name="emp_col_mobile", length = 12, nullable = false)
	private String mobile;
	
	@Column(name="emp_col_emailId")
	private String emailId;
	
	@Column(name="emp_col_password")
	private String password;

	@Column(name="emp_col_education")
	@ElementCollection
	private List<String> education;

	@Column(name="emp_col_language")
	@ElementCollection
	private List<String> language;
	
	@Column(name="emp_col_city")
	private String city;
	
	@Column(name="emp_col_address")
	private String address;
	
	@Column(name="emp_col_about")
	private String about;
}