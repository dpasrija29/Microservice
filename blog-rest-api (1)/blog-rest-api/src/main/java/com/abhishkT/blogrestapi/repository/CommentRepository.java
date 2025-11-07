package com.abhishkT.blogrestapi.repository;

import com.abhishkT.blogrestapi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    Comment findByEmail(String email);

    Comment findByNameAndEmail(String name,String email);

    Comment findByNameOrEmail(String name,String email);
}
