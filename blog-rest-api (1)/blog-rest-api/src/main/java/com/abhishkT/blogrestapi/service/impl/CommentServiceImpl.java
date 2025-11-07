package com.abhishkT.blogrestapi.service.impl;

import com.abhishkT.blogrestapi.entity.Comment;
import com.abhishkT.blogrestapi.entity.Post;
import com.abhishkT.blogrestapi.exception.ResourceNotFoundException;
import com.abhishkT.blogrestapi.repository.CommentRepository;
import com.abhishkT.blogrestapi.repository.PostRepository;
import com.abhishkT.blogrestapi.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;




    @Override
    public Comment createcomment(Long postId, Comment comment) {
        Post post= postRepository.findById(postId).orElseThrow(()->
                new ResourceNotFoundException("post","postId",postId));
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsPostId(Long postId) {


        return null;
    }

    @Override
    public Comment getCommentById(Long postId, Long commnetId) {
        // find  the post by id

        Post post=postRepository
                .findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",postId));

        // find comment by id
        Comment comment =commentRepository
                .findById(commnetId).orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",commnetId));

        // check post and comment not belong to each other

        if(!comment.getPost().getId().equals(post.getId())){
            throw new RuntimeException("post and comment not belong each other");
        }

        return comment;
    }

    @Override
    public Comment updateCommnt(Long postId, Long commnetId, Comment updateComment) {
        Post post=postRepository
                .findById(postId).orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",postId));

        // find comment by id
        Comment comment =commentRepository
                .findById(commnetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",commnetId));

        // check post and comment not belong to each other

        if (!updateComment.getPost().getId().equals(post.getId()))
        {
            throw new RuntimeException(("post and comment not belong to each other"));
        }
        comment.setName(updateComment.getName());
        comment.setBody(updateComment.getBody());
        comment.setEmail(updateComment.getEmail());


        // update comment


        return comment;
    }

    @Override
    public void deleteComment(Long postId, Long commentId) {
        Post post=postRepository
                .findById(postId).orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",postId));

        // find comment by id
        Comment comment =commentRepository
                .findById(commentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("post","postId",commentId));

        // check post and comment not belong to each other

        if (!comment.getPost().getId().equals(post.getId()))
        {
            throw new RuntimeException(("post and comment not belong to each other"));
        }
        commentRepository.deleteById(commentId);

    }

    @Override
    public Comment getCommentBYNameAndEmail(String name, String email) {
        return commentRepository.findByNameAndEmail(name,email);
    }
}
