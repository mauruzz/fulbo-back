package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface ReactionRepository extends JpaRepository<Reaction,Long> {

    public Set<Reaction> findByComment (Comment comment);


}
