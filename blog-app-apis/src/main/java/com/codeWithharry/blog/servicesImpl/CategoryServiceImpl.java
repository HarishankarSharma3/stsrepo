package com.codeWithharry.blog.servicesImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.blog.entities.Category;

import com.codeWithharry.blog.exceptions.ResourceNotFoundException;
import com.codeWithharry.blog.payloads.CategoryDto;

import com.codeWithharry.blog.repositories.CategoryRepo;
import com.codeWithharry.blog.services.CategoryService;
@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private CategoryRepo categoryRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		Category cat = this.modelMapper.map(categoryDto, Category.class);
		Category addedCategory = this.categoryRepo.save(cat);
		
		return this.modelMapper.map(addedCategory, CategoryDto.class);
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
		Category cat = this.categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Category id", categoryId));
          cat.setCategoryTitle(categoryDto.getCategoryTitle());
          cat.setCategoryDescription(categoryDto.getCategoryDescription());
		Category updateCate = this.categoryRepo.save(cat);
		
		return this.modelMapper.map(updateCate, CategoryDto.class);
	}

	@Override
	public void deleteCategory(Integer categoryId) {
		
		Category cat = this.categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));
		this.categoryRepo.delete(cat);
		
		
	}

	@Override
	public CategoryDto getCategory(Integer categoryId) {
		Category cat = this.categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));

		return this.modelMapper.map(cat, CategoryDto.class);
	}


	@Override
	public List<CategoryDto> getCategories() {
		
		List<Category> allCat = this.categoryRepo.findAll();
		List<CategoryDto> catDtos = allCat.stream().map((cat -> this.modelMapper.map(cat, CategoryDto.class))).collect(Collectors.toList());
		return catDtos;
		
	}

}
