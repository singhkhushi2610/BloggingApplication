package com.blog.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.entities.Comment;
import com.blog.entities.Post;
import com.blog.entities.User;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CommentDto;
import com.blog.repositories.CommentRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.services.CommentService;

@Service
public class CommentServiceImpl implements CommentService {
	
	@Autowired
	private PostRepository postRepo;
	
	@Autowired
	private CommentRepository commentRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public CommentDto createComment(CommentDto commentDto, String postId, String userId) {
	    
	    this.userRepo.findById(userId).orElseThrow(
	            () -> new ResourceNotFoundException("User", "Id", userId));

	    // Ensure Post exists
	    this.postRepo.findById(postId).orElseThrow(
	            () -> new ResourceNotFoundException("Post", "Id", postId));

	    // Map DTO to Comment entity
	    Comment comment = this.modelMapper.map(commentDto, Comment.class);

	    // Instead of setting whole objects, just set their IDs
	    comment.setPostId(postId);
	    comment.setUserId(userId);

	    Comment savedComment = this.commentRepo.save(comment);

	    return this.modelMapper.map(savedComment, CommentDto.class);
	}

	@Override
	public void deleteComment(String commentId) {
		Comment comment = this.commentRepo.findById(commentId).orElseThrow(
				() -> new ResourceNotFoundException("Comment", "Id", commentId));
		this.commentRepo.delete(comment);
	}

}
