package com.blog.controllers;

import com.blog.payloads.CategoryDto;
import com.blog.services.CategoryService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = CategoryController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.blog\\.Security\\..*" // exclude security beans
        )
)
@AutoConfigureMockMvc(addFilters = false)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CategoryService categoryService;

    // Test: Create Category
    @Test
    void testCreateCategory_Success() throws Exception {
        CategoryDto mockResponse = new CategoryDto();
        mockResponse.setCategoryId("1");
        mockResponse.setCategoryTitle("Technology");
        mockResponse.setCategoryDescription("Tech news and tutorials");

        Mockito.when(categoryService.createCategory(any(CategoryDto.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/api/categories/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "categoryTitle": "Technology",
                                  "categoryDescription": "Tech news and tutorials"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.categoryId").value("1"))
                .andExpect(jsonPath("$.categoryTitle").value("Technology"))
                .andExpect(jsonPath("$.categoryDescription").value("Tech news and tutorials"));
    }

    // Test: Update Category
    @Test
    void testUpdateCategory_Success() throws Exception {
        CategoryDto updatedCategory = new CategoryDto();
        updatedCategory.setCategoryId("1");
        updatedCategory.setCategoryTitle("Updated Tech");
        updatedCategory.setCategoryDescription("Updated description");

        Mockito.when(categoryService.updateCategory(any(CategoryDto.class), eq("1")))
                .thenReturn(updatedCategory);

        mockMvc.perform(put("/api/categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "categoryTitle": "Updated Tech",
                                  "categoryDescription": "Updated description"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value("1"))
                .andExpect(jsonPath("$.categoryTitle").value("Updated Tech"))
                .andExpect(jsonPath("$.categoryDescription").value("Updated description"));
    }

    // Test: Delete Category
    @Test
    void testDeleteCategory_Success() throws Exception {
        Mockito.doNothing().when(categoryService).deleteCategory("1");

        mockMvc.perform(delete("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Category Deleted Successfully"));
    }

    // Test: Get Category By ID
    @Test
    void testGetCategoryById_Success() throws Exception {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setCategoryId("1");
        categoryDto.setCategoryTitle("Science");
        categoryDto.setCategoryDescription("Science discoveries");

        Mockito.when(categoryService.getCategoryById("1")).thenReturn(categoryDto);

        mockMvc.perform(get("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryId").value("1"))
                .andExpect(jsonPath("$.categoryTitle").value("Science"))
                .andExpect(jsonPath("$.categoryDescription").value("Science discoveries"));
    }

    // Test: Get All Categories
    @Test
    void testGetAllCategories_Success() throws Exception {
        CategoryDto category1 = new CategoryDto();
        category1.setCategoryId("1");
        category1.setCategoryTitle("Tech");
        category1.setCategoryDescription("Tech content");

        CategoryDto category2 = new CategoryDto();
        category2.setCategoryId("2");
        category2.setCategoryTitle("Lifestyle");
        category2.setCategoryDescription("Daily life content");

        Mockito.when(categoryService.getAllCategories())
                .thenReturn(List.of(category1, category2));

        mockMvc.perform(get("/api/categories/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].categoryId").value("1"))
                .andExpect(jsonPath("$[1].categoryId").value("2"));
    }
}
