package com.deepanshu.blogrestapi.service;

import com.deepanshu.blogrestapi.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPosts();

    Post getPostById(Long id);

    Post createPost(Post newPost);

    Post updatePost(Long id,Post updatePost);

    void deletePost(Long id);
}
