package com.blog.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.blog.entities.Comment;

public interface CommentRepository extends MongoRepository<Comment, String> {

}
