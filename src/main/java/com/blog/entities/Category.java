package com.blog.entities;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "categories")
@NoArgsConstructor
@Getter
@Setter
public class Category {
    
    @Id
    private String categoryId; 
    
    private String categoryTitle;
    
    private String categoryDescription;
    
    private List<String> postIds = new ArrayList<>();
}
