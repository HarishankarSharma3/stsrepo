package com.codeWithharry.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
@Entity
@Table(name="Users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	private Integer id;
	@Column(name="User_Name", length = 50,nullable = false)
	private String name;
	
	@Column(name="User_Phone", length = 12,nullable = false)
	private String phone;
	
     @Email(message =" Not null")
	private String email;
	@Column(name="User_password",length = 12)
	private String passWord;
	
	
	

}
