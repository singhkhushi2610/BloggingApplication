package com.blog.services.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.blog.entities.Category;
import com.blog.payloads.CategoryDto;
import com.blog.repositories.CategoryRepository;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepo;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category;
    private CategoryDto categoryDto;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setCategoryId("1");
        category.setCategoryTitle("Technology");
        category.setCategoryDescription("Tech posts");

        categoryDto = new CategoryDto();
        categoryDto.setCategoryId("1");
        categoryDto.setCategoryTitle("Technology");
        categoryDto.setCategoryDescription("Tech posts");
    }

    @Test
    void testGetAllCategories() {
        List<Category> categories = List.of(category);
        when(categoryRepo.findAll()).thenReturn(categories);
        when(modelMapper.map(category, CategoryDto.class)).thenReturn(categoryDto);

        List<CategoryDto> result = categoryService.getAllCategories();

        assertEquals(1, result.size());
        assertEquals("Technology", result.get(0).getCategoryTitle());
        verify(categoryRepo, times(1)).findAll();
    }

    @Test
    void testCreateCategory() {
        when(modelMapper.map(categoryDto, Category.class)).thenReturn(category);
        when(categoryRepo.save(any(Category.class))).thenReturn(category);
        when(modelMapper.map(category, CategoryDto.class)).thenReturn(categoryDto);

        CategoryDto result = categoryService.createCategory(categoryDto);

        assertNotNull(result);
        assertEquals("Technology", result.getCategoryTitle());
    }

    @Test
    void testGetCategoryById() {
        when(categoryRepo.findById("1")).thenReturn(Optional.of(category));
        when(modelMapper.map(category, CategoryDto.class)).thenReturn(categoryDto);

        CategoryDto found = categoryService.getCategoryById("1");

        assertEquals("Technology", found.getCategoryTitle());
        verify(categoryRepo, times(1)).findById("1");
    }

    @Test
    void testDeleteCategory() {
        when(categoryRepo.findById("1")).thenReturn(Optional.of(category));

        categoryService.deleteCategory("1");

        verify(categoryRepo, times(1)).delete(category);
    }

    @Test
    void testUpdateCategory() {
        when(categoryRepo.findById("1")).thenReturn(Optional.of(category));
        when(categoryRepo.save(any(Category.class))).thenReturn(category);
        when(modelMapper.map(category, CategoryDto.class)).thenReturn(categoryDto);

        CategoryDto updated = categoryService.updateCategory(categoryDto, "1");

        assertEquals("Technology", updated.getCategoryTitle());
        verify(categoryRepo, times(1)).save(any(Category.class));
    }
}
