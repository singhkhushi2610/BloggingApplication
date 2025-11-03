package com.blog.controllers;

import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.services.FileService;
import com.blog.services.PostService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = PostController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.blog\\.Security\\..*" // exclude security package so Jwt beans are not scanned
        )
)
@AutoConfigureMockMvc(addFilters = false)
class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PostService postService;

    @MockBean
    private FileService fileService;

    // 1. Create Post
    @Test
    void testCreatePost_Success() throws Exception {
        PostDto postDto = new PostDto();
        postDto.setPostId("p1");
        postDto.setTitle("Test Post");
        postDto.setContent("This is a test post.");

        Mockito.when(postService.createPost(any(PostDto.class), eq("u1"), eq("c1")))
                .thenReturn(postDto);

        mockMvc.perform(post("/api/user/u1/category/c1/posts/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Test Post",
                                "content": "This is a test post."
                            }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Test Post"));
    }

    // 2. Update Post
    @Test
    void testUpdatePost_Success() throws Exception {
        PostDto updated = new PostDto();
        updated.setPostId("p1");
        updated.setTitle("Updated Title");

        Mockito.when(postService.updatePost(any(PostDto.class), eq("p1")))
                .thenReturn(updated);

        mockMvc.perform(put("/api/posts/p1/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Updated Title",
                                "content": "New Content"
                            }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Title"));
    }

    // 3. Get Post by ID
    @Test
    void testGetPostById_Success() throws Exception {
        PostDto postDto = new PostDto();
        postDto.setPostId("p1");
        postDto.setTitle("Sample Post");

        Mockito.when(postService.getPostById("p1")).thenReturn(postDto);

        mockMvc.perform(get("/api/posts/p1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Sample Post"));
    }

    // 4. Delete Post
    @Test
    void testDeletePost_Success() throws Exception {
        Mockito.doNothing().when(postService).deletePost("p1");

        mockMvc.perform(delete("/api/posts/p1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Post deleted successfully"));
    }

    // 5. Get All Posts
    @Test
    void testGetAllPosts_Success() throws Exception {
        PostDto post = new PostDto();
        post.setPostId("p1");
        post.setTitle("Test Post");

        PostResponse response = new PostResponse();
        response.setContent(Collections.singletonList(post));
        response.setPageNumber(0);
        response.setPageSize(10);
        response.setTotalElements(1L);
        response.setTotalPages(1);
        response.setLastPage(true);

        Mockito.when(postService.getAllPosts(anyInt(), anyInt(), anyString(), anyString()))
                .thenReturn(response);

        mockMvc.perform(get("/api/posts/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title").value("Test Post"));
    }

    // 6. Search Posts
    @Test
    void testSearchPosts_Success() throws Exception {
        PostDto post = new PostDto();
        post.setPostId("p1");
        post.setTitle("Search Result");

        PostResponse response = new PostResponse();
        response.setContent(Collections.singletonList(post));

        Mockito.when(postService.searchPosts(eq("keyword"), anyInt(), anyInt(), anyString(), anyString()))
                .thenReturn(response);

        mockMvc.perform(get("/api/posts/search/keyword"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title").value("Search Result"));
    }

    // 7. Upload Post Image
    @Test
    void testUploadPostImage_Success() throws Exception {
        MockMultipartFile mockImage = new MockMultipartFile("image", "test.jpg",
                MediaType.IMAGE_JPEG_VALUE, "fake-image-content".getBytes());

        PostDto postDto = new PostDto();
        postDto.setPostId("p1");
        postDto.setTitle("Post with Image");

        Mockito.when(postService.getPostById("p1")).thenReturn(postDto);
        Mockito.when(fileService.uploadImage(anyString(), any(MultipartFile.class)))
                .thenReturn("test.jpg");
        Mockito.when(postService.updatePost(any(PostDto.class), eq("p1")))
                .thenReturn(postDto);

        mockMvc.perform(multipart("/api/post/image/upload/p1")
                        .file(mockImage))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Post with Image"));
    }

    //8. Download Image
    @Test
    void testDownloadImage_Success() throws Exception {
        InputStream imageStream = new ByteArrayInputStream("fake-image-data".getBytes());
        Mockito.when(fileService.getResource(anyString(), eq("test.jpg"))).thenReturn(imageStream);

        mockMvc.perform(get("/api/post/image/test.jpg"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.IMAGE_JPEG));
    }
}
