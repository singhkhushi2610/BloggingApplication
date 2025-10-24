package com.blog.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Document(collection = "comments")
@Getter
@Setter
public class Comment {

    @Id
    private String id;   // MongoDB IDs are usually String/ObjectId
    
    private String content;

    // Instead of @ManyToOne, store reference IDs
    private String postId;  // reference to Post
    
    private String userId;  // reference to User
}
