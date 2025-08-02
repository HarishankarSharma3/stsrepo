package com.codeWithharry.blog.services;

import java.util.List;

import com.codeWithharry.blog.entities.Post;
import com.codeWithharry.blog.payloads.PostDto;
import com.codeWithharry.blog.payloads.PostResponse;

public interface PostServices {
	
	//create 
	
	
	PostDto createPost(PostDto postDto,Integer userId,Integer categoryId);
	//update
	PostDto updatePost(PostDto postDto,Integer postId);
	//delete
	 void deletePost(Integer postId);
	 
	//get
	
	 PostDto getPostById(Integer postId);
	 
	 //get all posts
	 
	 PostResponse getAllPost(Integer pageNumber,Integer pageSize,String sortBy,String sortDir);
	//get all post by category
	 
	 List<PostDto> getPostsByCategory(Integer categoryId);
	 
	 //get all post by User
	 
	 List<PostDto> getPostsByUser(Integer userId);
	 
	 //search post
	 
	 List<PostDto> searchPosts(String keywords);


}
