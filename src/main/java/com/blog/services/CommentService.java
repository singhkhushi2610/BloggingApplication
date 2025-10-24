package com.blog.services;

import com.blog.payloads.CommentDto;

public interface CommentService {
	
	CommentDto createComment(CommentDto commentDto, String postId, String userId);
	
	void deleteComment(String commentId);
}
