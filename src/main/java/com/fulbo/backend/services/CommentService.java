package com.fulbo.backend.services;

import com.fulbo.backend.entities.Comment;

import java.util.Set;
public interface CommentService {

    Comment addComment (Comment comment);

    Set<Comment> getComments ();

    Comment getComment (Long id);

    Set<Comment> listCommentsByUserId (Long id);

    Comment updateComment (Comment comment);

    void deleteComment (Long id);

}
