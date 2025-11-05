package com.myblog.blog_api.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.myblog.blog_api.entities.Post;

public interface PostRepository extends JpaRepository<Post, Long>{
    
}