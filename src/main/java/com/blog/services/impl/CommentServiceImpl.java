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
import com.blog.services.EmailService;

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

    @Autowired
    private EmailService emailService;

    @Override
    public CommentDto createComment(CommentDto commentDto, String postId, String userId) {


        User commentingUser = this.userRepo.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User", "Id", userId));


        Post post = this.postRepo.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post", "Id", postId));


        User postOwner = this.userRepo.findById(post.getUserId()).orElseThrow(
                () -> new ResourceNotFoundException("User (Post Owner)", "Id", post.getUserId()));


        Comment comment = this.modelMapper.map(commentDto, Comment.class);
        comment.setPostId(postId);
        comment.setUserId(userId);


        Comment savedComment = this.commentRepo.save(comment);


        try {
            String to = postOwner.getEmail();
            String subject = "New Comment on Your Post: " + post.getTitle();
            String body = "Hi " + postOwner.getName() + ",\n\n"
                    + "User " + commentingUser.getName() + " commented on your post:\n\n"
                    + "\"" + comment.getContent() + "\"\n\n"
                    + "You can log in to view and reply to this comment.\n\n"
                    + "— Scribe";

            emailService.sendEmail(to, subject, body);
            System.out.println("Email sent successfully to: " + to);

        } catch (Exception e) {
            System.out.println("Failed to send email notification: " + e.getMessage());
        }


        return this.modelMapper.map(savedComment, CommentDto.class);
    }

    @Override
    public void deleteComment(String commentId) {
        Comment comment = this.commentRepo.findById(commentId).orElseThrow(
                () -> new ResourceNotFoundException("Comment", "Id", commentId));
        this.commentRepo.delete(comment);
    }
}
