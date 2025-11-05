package com.myblog.blog_api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myblog.blog_api.dto.PostDto;
import com.myblog.blog_api.services.PostService;

@RequestMapping("/api/posts")
@RestController
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }
    
    @PostMapping
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto){
        PostDto createdPost = postService.createPost(postDto);
        return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }

    // --- FIX: This method was outside the class ---
    // --- It must be INSIDE the PostController { ... } braces ---
    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts() {
        // 1. Call the service to get the list of DTOs
        List<PostDto> posts = postService.getAllPosts();
        
        // 2. Return the list with a 200 OK status
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }
    
} // <-- This is the final closing brace for the class