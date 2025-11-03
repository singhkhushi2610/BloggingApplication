package com.blog.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "roles")
@NoArgsConstructor
@Getter
@Setter
public class Role {

    @Id
    private String id;   // MongoDB IDs are usually String/ObjectId
    
    private String name;
}
