package com.blog.services;

import java.util.List;

import com.blog.payloads.CategoryDto;

public interface CategoryService {
	
	CategoryDto createCategory(CategoryDto category);
	CategoryDto updateCategory(CategoryDto category, String categoryId);
	CategoryDto getCategoryById(String categoryId);
	List<CategoryDto> getAllCategories();
	void deleteCategory(String categoryId);
	
}
