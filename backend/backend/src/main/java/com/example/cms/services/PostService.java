package com.example.cms.services;

import com.example.cms.dto.PostDto;
import com.example.cms.models.Post;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PostService {
    PostDto createPost(PostDto postDto, String username);
    Page<PostDto> getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir);
    PostDto getPostById(int id);
    PostDto updatePost(PostDto postDto, int id);
    void deletePost(int id);
    List<PostDto> getPostsByUser(String username);
    PostDto publishPost(int id);
}
