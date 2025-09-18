package com.fulbo.backend.services;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Reaction;
import com.fulbo.backend.repositories.ReactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class ReactionServiceImpl implements ReactionService{

    @Autowired
    private ReactionRepository reactionRepository;

    @Override
    public Reaction addReaction(Reaction reaction) {
        Timestamp date = new Timestamp(System.currentTimeMillis());
        reaction.setDate(date);
        return reactionRepository.save(reaction);
    }

    @Override
    public Reaction updateReaction(Reaction reaction) {
        return reactionRepository.save(reaction);
    }

    @Override
    public Set<Reaction> getReactions() {
        return new LinkedHashSet<>(reactionRepository.findAll());
    }


    @Override
    public Reaction getReaction(Long id) {
        return reactionRepository.findById(id).get();
    }

    @Override
    public Set<Reaction> getReactionsFromComment(Comment comment) {
        return reactionRepository.findByComment(comment);
    }

    @Override
    public void deleteReaction(Long id) {
        Reaction reaction = new Reaction();
        reaction.setId(id);
        reactionRepository.delete(reaction);
    }
}
