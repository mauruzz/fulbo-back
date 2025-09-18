package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Publication;
import com.fulbo.backend.services.CommentService;
import com.fulbo.backend.services.PublicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private PublicationService publicationService;

    @PostMapping("/comment/save")
    public ResponseEntity<Comment> saveComment (@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.addComment(comment));
    }

    @PutMapping("/comment/")
    public ResponseEntity<Comment> updateComment (@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.updateComment(comment));
    }

    @GetMapping("/comment/")
    public ResponseEntity<?> getComments () {
        return ResponseEntity.ok(commentService.getComments());
    }

    @GetMapping("/comment/{id}")
    public Comment getCommentById (@PathVariable("id") Long id) {
        return commentService.getComment(id);
    }

    @GetMapping("/comment/publication/{id}")
    public ResponseEntity<?> listCommentsFromPublication(@PathVariable("id") Long id) {
        Publication publication = publicationService.getPublication(id);
        Set<Comment> comments = publication.getComments();

        //  Ordeno por ID los comentarios
        comments.stream().sorted((o1, o2) -> {
            int comp = o1.getId().compareTo(o2.getId());
            return comp;
        });


        return ResponseEntity.ok(comments);
    }

    @GetMapping("/comment/user/{id}")
    public Set<Comment> listCommentsByUserId (@PathVariable("id") Long id) {
        return commentService.listCommentsByUserId(id);
    }

    @DeleteMapping("/comment/{id}")
    public void deleteComment (@PathVariable("id") Long id) {
        commentService.deleteComment(id);
    }

}
