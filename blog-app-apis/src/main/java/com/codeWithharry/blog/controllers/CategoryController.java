package com.codeWithharry.blog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeWithharry.blog.payloads.ApiResponse;
import com.codeWithharry.blog.payloads.CategoryDto;

import com.codeWithharry.blog.services.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
	//create category
	@PostMapping("/")
	public ResponseEntity<CategoryDto> createCategory(@Valid@RequestBody CategoryDto categoryDto)
	{
		CategoryDto createCategory = this.categoryService.createCategory(categoryDto);
	return new ResponseEntity<>(createCategory,HttpStatus.CREATED);
	
	}
	
	//update Category

	@PutMapping("/{categoryId}")
	public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto categoryDto, @PathVariable("categoryId") Integer cid)
	{
		CategoryDto updatedCategory = this.categoryService.updateCategory(categoryDto, cid);
		return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
	}
	
	// delete user
		@DeleteMapping("/{categoryId}")
		public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Integer categoryId)
		{
			this.categoryService.deleteCategory(categoryId);
			return new ResponseEntity<ApiResponse>(new ApiResponse("Category deleted Successfully",true),HttpStatus.OK );
		}
	
	

		// get user
		@GetMapping("/")
		public ResponseEntity<List<CategoryDto>> getAllUser()
		{
			return new ResponseEntity<List<CategoryDto>>((this.categoryService.getCategories()),HttpStatus.OK);
		}
		
		@GetMapping("/{categoryId}")
		public ResponseEntity<CategoryDto>getSingleUser(@PathVariable Integer categoryId)
		{
			return new ResponseEntity<CategoryDto>((this.categoryService.getCategory(categoryId)),HttpStatus.OK);
			}
		
		
	
	
	
	
}
