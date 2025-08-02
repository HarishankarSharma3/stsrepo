package com.codeWithharry.blog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.codeWithharry.blog.repositories.UserRepo;

@SpringBootTest
class BlogAppApisApplicationTests {

	@Autowired
	private UserRepo userRepo;
	
	
	@Test
	void contextLoads() {
	}

	
	@Test
	public void repotest()
	{
		String className = this.userRepo.getClass().getName();
		System.out.println(className);
		String packName=this.userRepo.getClass().getPackageName();
		System.out.println(packName);
		
	}
}
