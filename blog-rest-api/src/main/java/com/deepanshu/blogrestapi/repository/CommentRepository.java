package com.deepanshu.blogrestapi.repository;

import com.deepanshu.blogrestapi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
Comment findByEmail(String email);
Comment findByNameOrEmail(String name,String email);
}
