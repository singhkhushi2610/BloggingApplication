package com.blog.services.impl;

import com.blog.entities.Comment;
import com.blog.entities.Post;
import com.blog.entities.User;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CommentDto;
import com.blog.repositories.CommentRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommentServiceImplTest {

    @Mock
    private PostRepository postRepo;

    @Mock
    private CommentRepository commentRepo;

    @Mock
    private UserRepository userRepo;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CommentServiceImpl commentService;

    private Comment comment;
    private CommentDto commentDto;
    private User user;
    private Post post;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId("user123");

        post = new Post();
        post.setPostId("post123");

        comment = new Comment();
        comment.setId("comment123");
        comment.setPostId("post123");
        comment.setUserId("user123");
        comment.setContent("Sample comment");

        commentDto = new CommentDto();
        commentDto.setId("comment123");
        commentDto.setContent("Sample comment");
    }

    @Test
    void testCreateComment_Success() {
        // Mocking repository behavior
        when(userRepo.findById("user123")).thenReturn(Optional.of(user));
        when(postRepo.findById("post123")).thenReturn(Optional.of(post));
        when(modelMapper.map(commentDto, Comment.class)).thenReturn(comment);
        when(commentRepo.save(comment)).thenReturn(comment);
        when(modelMapper.map(comment, CommentDto.class)).thenReturn(commentDto);

        // Execution
        CommentDto saved = commentService.createComment(commentDto, "post123", "user123");

        // Verification
        assertNotNull(saved);
        assertEquals("Sample comment", saved.getContent());
        verify(commentRepo, times(1)).save(comment);
    }

    @Test
    void testCreateComment_UserNotFound() {
        when(userRepo.findById("user123")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () ->
                commentService.createComment(commentDto, "post123", "user123"));
    }

    @Test
    void testCreateComment_PostNotFound() {
        when(userRepo.findById("user123")).thenReturn(Optional.of(user));
        when(postRepo.findById("post123")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                commentService.createComment(commentDto, "post123", "user123"));
    }

    @Test
    void testDeleteComment_Success() {
        when(commentRepo.findById("comment123")).thenReturn(Optional.of(comment));
        doNothing().when(commentRepo).delete(comment);

        commentService.deleteComment("comment123");

        verify(commentRepo, times(1)).delete(comment);
    }

    @Test
    void testDeleteComment_NotFound() {
        when(commentRepo.findById("comment123")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                commentService.deleteComment("comment123"));
    }
}
