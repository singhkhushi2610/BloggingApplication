package com.blog.services;

import java.util.List;

import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;

public interface PostService {
	PostDto createPost(PostDto postDto, String userId, String categoryId);
	PostDto updatePost(PostDto postDto, String postId);
	PostDto getPostById(String postId);
	
	PostResponse getPostByCategory(String categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	PostResponse getPostByUser(String userId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	PostResponse searchPosts(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	
	List<PostDto> getAllPosts();
	void deletePost(String postId);
}
