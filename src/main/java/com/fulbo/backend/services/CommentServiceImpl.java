package com.fulbo.backend.services;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.repositories.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class CommentServiceImpl implements CommentService{

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment addComment(Comment comment) {
        Timestamp date = new Timestamp(System.currentTimeMillis());
        comment.setDate(date);
        return commentRepository.save(comment);
    }

    @Override
    public Set<Comment> getComments() {
        LinkedHashSet<Comment> comSet = new LinkedHashSet<>(commentRepository.findAllByOrderByIdDesc());
        System.out.println("SET DE COMENTARIOS ");
        comSet.forEach(System.out::println);
        return comSet;
    }

    @Override
    public Comment getComment(Long id) {
        return commentRepository.findById(id).get();
    }

    @Override
    public Set<Comment> listCommentsByUserId(Long id) {
        return new LinkedHashSet<>(commentRepository.findByUser_Id(id));
    }

    @Override
    public Comment updateComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long id) {
        Comment comment = new Comment();
        comment.setId(id);
        commentRepository.delete(comment);
    }

}
