package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    public Set<Comment> findByUser_Id (Long id);

    public Set<Comment> findAllByOrderByIdDesc();

}
