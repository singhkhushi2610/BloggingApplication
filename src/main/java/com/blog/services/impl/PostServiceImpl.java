package com.blog.services.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.User;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CategoryDto;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.payloads.UserDto;
import com.blog.repositories.CategoryRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.services.PostService;

@Service
public class PostServiceImpl implements PostService {
	
	@Autowired
	private PostRepository postRepo;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private CategoryRepository categoryRepo;
	
	@Autowired
	private ModelMapper modelMapper;

    @Override
    public PostDto createPost(PostDto postDto, String userId, String categoryId) {

        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));

        Category category = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "Id", categoryId));

        Post post = this.modelMapper.map(postDto, Post.class);
        post.setUserId(userId);
        post.setCategoryId(categoryId);
        post.setImageName("default.png");
        post.setAddedDate(new Date());

        Post createdPost = this.postRepo.save(post);

        PostDto savedPost = this.modelMapper.map(createdPost, PostDto.class);
        savedPost.setUser(this.modelMapper.map(user, UserDto.class));
        savedPost.setCategory(this.modelMapper.map(category, CategoryDto.class));

        return savedPost;
    }


    @Override
	public PostDto updatePost(PostDto postDto, String postId) {
		Post post = this.postRepo.findById(postId).orElseThrow(
				() -> new ResourceNotFoundException("Post", "Id", postId));
		post.setTitle(postDto.getTitle());
		post.setContent(postDto.getContent());
		post.setImageName(postDto.getImageName());
		post.setAddedDate(new Date());
		
		Post updatedPost = this.postRepo.save(post); // ✅ Save it
	    return this.modelMapper.map(updatedPost, PostDto.class);
	    
	}

	@Override
	public PostDto getPostById(String postId) {
		 Post post = this.postRepo.findById(postId).orElseThrow(
				 () -> new ResourceNotFoundException("Post", "Id", postId));
		return this.modelMapper.map(post, PostDto.class);
	}

	@Override
	public PostResponse getPostByCategory(String categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
	    Category category = this.categoryRepo.findById(categoryId)
	            .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

	    Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	    Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, sort);
	    Page<Post> pagePost = this.postRepo.findByCategoryId(categoryId, pageable);

	    return createPostResponse(pagePost);
	}

	@Override
	public PostResponse getPostByUser(String userId, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
	    User user = this.userRepo.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));

	    Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	    Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, sort);
	    Page<Post> pagePost = this.postRepo.findByUserId(userId, pageable);

	    return createPostResponse(pagePost);
	}
	
	@Override
	public List<PostDto> getAllPosts() {
		List<Post> posts = this.postRepo.findAll();
		List<PostDto> postDtos = posts.stream().map(
				post -> this.modelMapper.map(post, PostDto.class)).collect(
				Collectors.toList());
		return postDtos;
	}

	@Override
	public PostResponse getAllPosts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
		
		Sort sort = (sortDir.equalsIgnoreCase("asc")) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
		Page<Post> pagePost = this.postRepo.findAll(pageable);
		
		List<Post> posts = pagePost.getContent();
		List<PostDto> postDtos = posts.stream().map(
				post -> this.modelMapper.map(post, PostDto.class)).collect(
				Collectors.toList());
		
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(postDtos);
		postResponse.setPageNumber(pagePost.getNumber());
		postResponse.setPageSize(pagePost.getSize());
		postResponse.setTotalElements(pagePost.getTotalElements());
		postResponse.setTotalPages(pagePost.getTotalPages());
		postResponse.setLastPage(pagePost.isLast());
		return postResponse;
	}

	@Override
	public void deletePost(String postId) {
		Post post = this.postRepo.findById(postId).orElseThrow(
				() -> new ResourceNotFoundException("Post", "Id", postId));
		this.postRepo.delete(post);
		
	}

	@Override
	public PostResponse searchPosts(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
	    Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	    Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, sort);
	    Page<Post> pagePost = this.postRepo.findByTitleContainingIgnoreCase(keyword, pageable);

	    return createPostResponse(pagePost);
	}
	
	private PostResponse createPostResponse(Page<Post> pagePost) {
	    List<PostDto> postDtos = pagePost.getContent().stream()
	            .map(post -> this.modelMapper.map(post, PostDto.class)).toList();

	    PostResponse postResponse = new PostResponse();
	    postResponse.setContent(postDtos);
	    postResponse.setPageNumber(pagePost.getNumber() + 1);
	    postResponse.setPageSize(pagePost.getSize());
	    postResponse.setTotalElements(pagePost.getTotalElements());
	    postResponse.setTotalPages(pagePost.getTotalPages());
	    postResponse.setLastPage(pagePost.isLast());

	    return postResponse;
	}

}
