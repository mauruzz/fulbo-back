package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Publication;
import com.fulbo.backend.entities.Reaction;
import com.fulbo.backend.services.CommentService;
import com.fulbo.backend.services.PublicationService;
import com.fulbo.backend.services.ReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ReactionController {

    @Autowired
    private ReactionService reactionService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private PublicationService publicationService;

    @PostMapping("/reaction/save")
    public ResponseEntity<Reaction> saveReaction (@RequestBody Reaction reaction) {
        return ResponseEntity.ok(reactionService.addReaction(reaction));
    }

    @PutMapping("/reaction/")
    public ResponseEntity<Reaction> updateReaction (@RequestBody Reaction reaction) {
        return ResponseEntity.ok(reactionService.updateReaction(reaction));
    }

    @GetMapping("/reaction/comment/{id}")
    public ResponseEntity<?> listRactionsFromComment (@PathVariable("id") Long id) {
        Comment comment = commentService.getComment(id);
        Set<Reaction> reactions = comment.getReactions();
        return ResponseEntity.ok(reactions);
    }

    @GetMapping("/reaction/publication/{id}")
    public ResponseEntity<?> listRactionsFromPublication (@PathVariable("id") Long id) {
        Publication publication = publicationService.getPublication(id);
        Set<Reaction> reactions = publication.getReactions();
        return ResponseEntity.ok(reactions);
    }

    @GetMapping("/reaction/{id}")
    public Reaction getReactionById (@PathVariable("id") Long id) {
        return reactionService.getReaction(id);
    }

    @GetMapping("/reaction/")
    public ResponseEntity<?> listReactions () {
        return ResponseEntity.ok(reactionService.getReactions());
    }

    @DeleteMapping("/reaction/{id}")
    public void deleteReaction (@PathVariable("id") Long id) {
        reactionService.deleteReaction(id);
    }


}
