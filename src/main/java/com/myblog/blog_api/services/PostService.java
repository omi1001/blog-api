package com.myblog.blog_api.services;
import java.util.List;

import com.myblog.blog_api.dto.PostDto;

public interface PostService {
    PostDto createPost(PostDto postDto);
    List<PostDto> getAllPosts();
    PostDto getPostById(long id);
    PostDto updatePost(PostDto postDto, long id);
    void deletePostById(long id);
}
