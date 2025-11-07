package com.abhishkT.blogrestapi.service;

import com.abhishkT.blogrestapi.entity.Comment;

import java.util.List;

public interface CommentService {

    Comment createcomment(Long postId, Comment comment);

    List<Comment> getCommentsPostId(Long postId);

    Comment getCommentById(Long postId, Long commnetId);

    Comment updateCommnt(Long postId,Long commnetId, Comment updateComment);

    void deleteComment(Long postId,Long commentId);

    Comment getCommentBYNameAndEmail(String name ,String email) ;


}
