package com.codeWithharry.blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.codeWithharry.blog.entities.Category;
import com.codeWithharry.blog.entities.Post;
import com.codeWithharry.blog.entities.User;

public interface PostRepo  extends JpaRepository<Post, Integer> {

	
	List<Post> findByUser(User user);
	List<Post> findByCategory(Category category);
	/*
	 * @Query("SELECT p FROM Post p WHERE p.postTitle LIKE %:keyword%") List<Post>
	 * searchByTitle(@Param("keyword") String keyword);
	 */
    List<Post> findByTitleContaining(String keyword);	

}
