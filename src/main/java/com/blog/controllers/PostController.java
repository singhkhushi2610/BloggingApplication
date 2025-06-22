package com.blog.controllers;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.entities.Post;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.PostDto;
import com.blog.services.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class PostController {
	
	@Autowired
	private PostService postService;
	
	@PostMapping("/user/{userId}/category/{categoryId}/posts/")
	public ResponseEntity<PostDto> createPost(@Valid @RequestBody PostDto postDto,
			@PathVariable Integer userId, @PathVariable Integer categoryId) {
		PostDto createdPostDto = this.postService.createPost(postDto, userId, categoryId);
		
		return new ResponseEntity<>(createdPostDto, HttpStatus.CREATED);
	}
	
	@PutMapping("/posts/{postId}/")
	public ResponseEntity<PostDto> updatePost(@Valid @RequestBody PostDto postDto,
			@PathVariable Integer postId) {
		PostDto updatedPostDto = this.postService.updatePost(postDto, postId);
		return new ResponseEntity<>(updatedPostDto, HttpStatus.OK);
	}
	
	@GetMapping("/posts/{postId}")
	public ResponseEntity<PostDto> getPostById(@Valid @PathVariable Integer postId) {
		return ResponseEntity.ok(this.postService.getPostById(postId));
	}
	
	@GetMapping("/category/{categoryId}/posts/")
	public ResponseEntity<List<PostDto>> getPostByCategory(@Valid 
			@PathVariable Integer categoryId) {
		List<PostDto> postDtos = this.postService.getPostByCategory(categoryId);
		return ResponseEntity.ok(postDtos);
	}
	
	@GetMapping("/user/{userId}/posts/")
	public ResponseEntity<List<PostDto>> getPostByUser(@Valid 
			@PathVariable Integer userId) {
		List<PostDto> postDtos = this.postService.getPostByUser(userId);
		return ResponseEntity.ok(postDtos);
	}
	
	@GetMapping("/posts/")
	public ResponseEntity<List<PostDto>> getAllPosts() {
		return ResponseEntity.ok(this.postService.getAllPosts());
	}
	
	@DeleteMapping("/posts/{postId}")
	public ResponseEntity<?> deletePost(@PathVariable Integer postId) {
		this.postService.deletePost(postId);
		return ResponseEntity.ok(Map.of("message", "Post deleted successfully"));
	}


	@GetMapping("/posts/search/{keyword}")
	public ResponseEntity<List<PostDto>> searchPosts(@PathVariable String keyword) {
	    List<PostDto> postDtos = this.postService.searchPosts(keyword);
	    return ResponseEntity.ok(postDtos);

	}
	
	
}
