package com.codeWithharry.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {

	private int id;
	
    @NotEmpty
	@Size(min = 4,message = "User Name must be min 4 character!!")
	private String name;
    
    
	@Email(message = "Email Id is not valid !!!")
	private String email;
     
	@NotEmpty
	@Size(min = 3, max = 10 , message = "Password must be min of 3 characters and max of 10 character!!!")
	private String password;
	@NotNull
	private String about;

	
	

}
