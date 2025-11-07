package com.deepanshu.blogrestapi.service;

import com.deepanshu.blogrestapi.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment createComment(long postId,Comment comment);
    List<Comment> getCommentByPostId(Long postId);
    Comment getCommentById(Long postId,Long commentId);

    Comment updateComment(Long postId,Long commentId,Comment updateComment);

    void deleteComment(Long postId,Long commentId);
    Comment getCommentByNameOrEmail(String name,String email);


}
