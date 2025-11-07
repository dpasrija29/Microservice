package com.abhishkT.blogrestapi.controller;

import com.abhishkT.blogrestapi.entity.Comment;
import com.abhishkT.blogrestapi.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/posts")
@RestController
public class CommentController {

    @Autowired
    private CommentService commentService;

   @PostMapping("/{postId}/comments")
    public ResponseEntity<Comment> createComment(@PathVariable("postId")Long postId,
                                              @Valid @RequestBody Comment comment){
        var data =commentService.createcomment(postId,comment);


        return  new ResponseEntity<>(data, HttpStatus.CREATED) ;
}


    @GetMapping("/{postId}/comments")
    public ResponseEntity<Comment> getCommentByPostId(@PathVariable("postId") Long postId) {

        return new ResponseEntity<>(null, HttpStatus.OK);
    }

    @GetMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<Comment> getCommentById(@PathVariable("postId") Long postId, @PathVariable("commentId") Long commentId) {
        var data = commentService.getCommentById(postId, commentId);
        if(data!=null){
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(data, HttpStatus.OK);
    }
    @PutMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<Comment> updateComment(@PathVariable("postId") Long postId,
                                                 @PathVariable("commentId") Long commentId,
                                                 @Valid @RequestBody Comment comment) {
        var data = commentService.updateCommnt(postId, commentId,comment);
        if(data!=null){
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(data, HttpStatus.OK);
    }

    @DeleteMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<String> updateComment(@PathVariable("postId") Long postId, @PathVariable("commentId") Long commentId) {
        commentService.deleteComment(postId, commentId);
        return new ResponseEntity<>("Post deleted sucessfully", HttpStatus.OK);
    }

    @GetMapping ("/{postId}/comments/{name}/{email}")
    public ResponseEntity<Comment> getCommentByNameAndEmail (@PathVariable("postId") Long postId,
                                                             @PathVariable("name") String name,
                                                             @PathVariable("email") String email){

        var data = commentService.getCommentBYNameAndEmail(name,email);
        return new ResponseEntity<>(data, HttpStatus.NOT_FOUND);
    }


}
