package com.blog.controllers;

import com.blog.payloads.ApiResponse;
import com.blog.payloads.CommentDto;
import com.blog.services.CommentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = CommentController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.blog\\.Security\\..*" // exclude security beans
        )
)
@AutoConfigureMockMvc(addFilters = false)
class CommentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CommentService commentService;

    // Test: Create comment successfully
    @Test
    void testCreateComment_Success() throws Exception {
        CommentDto inputDto = new CommentDto();
        inputDto.setContent("Nice post!");

        CommentDto savedDto = new CommentDto();
        savedDto.setId("1");
        savedDto.setContent("Nice post!");

        Mockito.when(commentService.createComment(any(CommentDto.class), eq("10"), eq("5")))
                .thenReturn(savedDto);

        mockMvc.perform(post("/api/post/10/user/5/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "content": "Nice post!"
                            }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.content").value("Nice post!"));
    }

    // Test: Delete comment successfully
    @Test
    void testDeleteComment_Success() throws Exception {
        Mockito.doNothing().when(commentService).deleteComment("1");

        mockMvc.perform(delete("/api/comments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Comment deleted successfully"))
                .andExpect(jsonPath("$.success").value(true));
    }
}
