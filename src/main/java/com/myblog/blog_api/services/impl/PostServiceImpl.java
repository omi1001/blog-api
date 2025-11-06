package com.myblog.blog_api.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.myblog.blog_api.dto.PostDto;
import com.myblog.blog_api.entities.Post;
import com.myblog.blog_api.exceptions.ResourceNotFoundException;
import com.myblog.blog_api.repositories.PostRepository;
import com.myblog.blog_api.services.PostService;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    public PostServiceImpl(PostRepository postRepository){
        this.postRepository = postRepository;
    }

    @Override
    public PostDto createPost(PostDto postDto){  
        Post post = mapToEntity(postDto);
        Post newPost = postRepository.save(post);
        PostDto newPostDto = mapToDto(newPost);
        return newPostDto;
    }

    @Override
    public List<PostDto> getAllPosts(){
         List<Post> posts = postRepository.findAll();
         
         // FIX 1: It should be "List<PostDto>", not "Link<PostDto>"
         // FIX 2: The method is "mapToDto" (camelCase), not "maptoDto"
         List<PostDto> postDtos = posts.stream()
                                     .map(this::mapToDto)
                                     .collect(Collectors.toList());

         return postDtos;
    }

    @Override
    public PostDto getPostById(long id){
        Post post = postRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
        return mapToDto(post);
    }

    @Override
    public PostDto updatePost(PostDto postDto, long id){

        Post post = postRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent());
        Post UpdatePost = postRepository.save(post);
        return mapToDto(UpdatePost);
    }

    @Override
    public void deletePostById(long id){
        Post post = postRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
                    postRepository.delete(post);

    }

    private PostDto mapToDto(Post post){ 
        PostDto postDto = new PostDto();
        postDto.setId(post.getId());
        postDto.setTitle(post.getTitle()); 
        postDto.setDescription(post.getDescription());
        postDto.setContent(post.getContent());
        return postDto;
    }
    
    private Post mapToEntity(PostDto postDto){
        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent());
        return post;
    }

    
}