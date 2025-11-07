package com.deepanshu.blogrestapi.service.impl;

import com.deepanshu.blogrestapi.entity.Post;
import com.deepanshu.blogrestapi.repository.PostRepository;
import com.deepanshu.blogrestapi.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PostServiceImpl implements PostService {
    @Autowired
    PostRepository postRepository;
    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id) {
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("resource not found"));
        return post;
    }

    @Override
    public Post createPost(Post newPost) {
        return postRepository.save(newPost);
    }

    @Override
    public Post updatePost(Long id, Post updatePost) {
        //get post by id from DB
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("resource not found"));
        //get updated DATA
        post.setTitle(updatePost.getTitle());
        post.setDescription(updatePost.getDescription());
        post.setContent(updatePost.getContent());

        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id) {
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("resource not found"));
        postRepository.deleteById(id);
    }
}
