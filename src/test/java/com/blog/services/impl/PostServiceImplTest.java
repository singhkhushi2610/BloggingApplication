package com.blog.services.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.User;
import com.blog.payloads.PostDto;
import com.blog.repositories.CategoryRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.services.impl.PostServiceImpl;

@ExtendWith(MockitoExtension.class)
class PostServiceImplTest {

    @Mock
    private PostRepository postRepo;

    @Mock
    private UserRepository userRepo;

    @Mock
    private CategoryRepository categoryRepo;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private PostServiceImpl postService;

    private Post post;
    private PostDto postDto;
    private User user;
    private Category category;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId("u1");
        user.setName("Khushi");
        user.setEmail("test@gmail.com");

        category = new Category();
        category.setCategoryId("c1");
        category.setCategoryTitle("Tech");

        post = new Post();
        post.setPostId("p1");
        post.setTitle("My first post");
        post.setContent("Hello, this is a test post");
        post.setUserId(user.getId());
        post.setCategoryId(category.getCategoryId());

        postDto = new PostDto();
        postDto.setPostId("p1");
        postDto.setTitle("My first post");
        postDto.setContent("Hello, this is a test post");
    }

    @Test
    void testCreatePost() {
        // Mock dependencies
        when(userRepo.findById("u1")).thenReturn(Optional.of(user));
        when(categoryRepo.findById("c1")).thenReturn(Optional.of(category));
        when(modelMapper.map(postDto, Post.class)).thenReturn(post);
        when(postRepo.save(any(Post.class))).thenReturn(post);
        when(modelMapper.map(post, PostDto.class)).thenReturn(postDto);

        PostDto result = postService.createPost(postDto, "u1", "c1");

        assertNotNull(result);
        assertEquals("My first post", result.getTitle());
        verify(postRepo, times(1)).save(any(Post.class));
    }

    @Test
    void testGetPostById() {
        when(postRepo.findById("p1")).thenReturn(Optional.of(post));
        when(modelMapper.map(post, PostDto.class)).thenReturn(postDto);

        PostDto found = postService.getPostById("p1");

        assertEquals("My first post", found.getTitle());
        verify(postRepo, times(1)).findById("p1");
    }

    @Test
    void testDeletePost() {
        when(postRepo.findById("p1")).thenReturn(Optional.of(post));

        postService.deletePost("p1");

        verify(postRepo, times(1)).delete(post);
    }

    @Test
    void testUpdatePost() {
        PostDto updatedDto = new PostDto();
        updatedDto.setTitle("Updated Title");
        updatedDto.setContent("Updated Content");

        when(postRepo.findById("p1")).thenReturn(Optional.of(post));
        when(postRepo.save(any(Post.class))).thenReturn(post);
        when(modelMapper.map(post, PostDto.class)).thenReturn(updatedDto);

        PostDto result = postService.updatePost(updatedDto, "p1");

        assertEquals("Updated Title", result.getTitle());
        verify(postRepo, times(1)).save(any(Post.class));
    }
}
