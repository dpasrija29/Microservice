package com.abhishkT.blogrestapi.service;

import com.abhishkT.blogrestapi.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPost();


    Post getPostById(Long id);
    Post createPost(Post newPost);
    Post updatePost(Long id, Post updatePost);
    void deletePost (Long id);
}
