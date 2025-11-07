package com.abhishkT.blogrestapi.controller;


import com.abhishkT.blogrestapi.entity.Post;
import com.abhishkT.blogrestapi.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/api/posts")
@RestController
public class PostController {
    @Autowired
    private PostService postService;

    @GetMapping
    public ResponseEntity <List<Post>> getAllPost(){
        var data=postService.getAllPost();
        return new ResponseEntity<>(data, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Post>  getPostById (@PathVariable("id") Long id){
        var data=postService.getPostById(id);
        if(data!=null){
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
    @PostMapping
    public ResponseEntity<Post> createPost (@Valid @RequestBody Post post){
        var data=postService.createPost(post);
        return new ResponseEntity<>(data, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public  ResponseEntity<Post>  updatePost (@Valid @PathVariable ("id") Long id, @RequestBody Post post) {
        var data= postService.updatePost(id,post);
        if(data!=null){
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost (@PathVariable ("id") Long id) {
        postService.deletePost(id);
        return new ResponseEntity<>("Post deleted sucessfully", HttpStatus.OK);
    }

}
