package com.blog.entities;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Document(collection = "posts")
@Getter
@Setter
public class Post {
    
    @Id
    private String postId; 
    
    private String title;
    
    private String content;
    
    private String imageName;
    
    private Date addedDate;
    
    // Instead of @ManyToOne, just store reference IDs
    private String categoryId;   // reference to Category
    
    private String userId;       // reference to User
    
    // Instead of @OneToMany, store comment IDs
    private Set<String> commentIds = new HashSet<>();
}
