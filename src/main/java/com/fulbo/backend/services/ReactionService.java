package com.fulbo.backend.services;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Reaction;

import java.util.Set;

public interface ReactionService {

    Reaction addReaction (Reaction reaction);

    Reaction updateReaction (Reaction reaction);

    Set<Reaction> getReactions();

    Reaction getReaction (Long id);

    Set<Reaction> getReactionsFromComment (Comment comment);

    void deleteReaction (Long id);
}
