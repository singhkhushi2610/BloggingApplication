package com.blog.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.blog.entities.Post;

public interface PostRepository extends MongoRepository<Post, String> {

    Page<Post> findByUserId(String userId, Pageable pageable);

    Page<Post> findByCategoryId(String categoryId, Pageable pageable);

    Page<Post> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
