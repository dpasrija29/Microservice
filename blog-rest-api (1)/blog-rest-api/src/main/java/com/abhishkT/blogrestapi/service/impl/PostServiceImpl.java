package com.abhishkT.blogrestapi.service.impl;

import com.abhishkT.blogrestapi.entity.Post;
import com.abhishkT.blogrestapi.exception.ResourceNotFoundException;
import com.abhishkT.blogrestapi.repository.PostRepository;
import com.abhishkT.blogrestapi.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService{

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllPost() {
        return postRepository.findAll();
    }



    public  Post getPostById(Long id) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("post","postId",id));
            return post;
        }

    @Override
    public Post createPost(Post newPost) {


        return postRepository.save(newPost);

    }

    @Override
    public Post updatePost(Long id, Post updatePost) {

        Post post = postRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("post","postId",id));
// get Update data
        post.setTitle(updatePost.getTitle());
        post.setDescription(updatePost.getDescription());
        post.setContent(updatePost.getContent());

        //save post
        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id) {

        Post post =postRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("post","postId",id));
        // delete post
        postRepository.deleteById(id);




    }


}
