package com.deepanshu.blogrestapi.service.impl;

import com.deepanshu.blogrestapi.entity.Comment;
import com.deepanshu.blogrestapi.entity.Post;
import com.deepanshu.blogrestapi.repository.CommentRepository;
import com.deepanshu.blogrestapi.repository.PostRepository;
import com.deepanshu.blogrestapi.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private PostRepository postRepository;
    @Override
    public Comment createComment(long postId, Comment newComment) {
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new RuntimeException("Resource not found"));
        newComment.setPost(post);
        return commentRepository.save(newComment);
    }

    @Override
    public List<Comment> getCommentByPostId(Long postId ){
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new RuntimeException("Resource not found"));

       // List<Comment> comments=commentRepository.findAllById(post.getId());


        return null;
    }

    @Override
    public Comment getCommentById(Long postId, Long commentId) {
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new RuntimeException("Resource not found"));
        Comment comment=commentRepository.findById(commentId).orElseThrow(()->new RuntimeException("resource not found"));
        if(!comment.getPost().getId().equals(post.getId())){
            throw new RuntimeException("Post and Comment not belong to each other");
        }


        return comment;
    }

    @Override
    public Comment updateComment(Long postId, Long commentId, Comment updateComment) {
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new RuntimeException("Resource not found"));
        Comment comment=commentRepository.findById(commentId).orElseThrow(()->new RuntimeException("resource not found"));
        if(!comment.getPost().getId().equals(post.getId())){
            throw new RuntimeException("Post and Comment not belong to each other");
        }
        comment.setName(updateComment.getName());
        comment.setEmail(updateComment.getEmail());
        comment.setBody(updateComment.getBody());
        return commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long postId, Long commentId) {
        Post post=postRepository.findById(postId)
                .orElseThrow(()->new RuntimeException("Resource not found"));
        Comment comment=commentRepository.findById(commentId).orElseThrow(()->new RuntimeException("resource not found"));
        if(!comment.getPost().getId().equals(post.getId())){
            throw new RuntimeException("Post and Comment not belong to each other");
        }
        commentRepository.deleteById(commentId);
    }

    @Override
    public Comment getCommentByNameOrEmail(String name, String email) {
        return commentRepository.findByNameOrEmail(name,email);
    }
}
