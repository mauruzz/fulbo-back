package com.fulbo.backend.services;

import com.fulbo.backend.entities.Comment;
import com.fulbo.backend.entities.Publication;
import com.fulbo.backend.repositories.CommentRepository;
import com.fulbo.backend.repositories.PublicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class PublicationServiceImpl implements PublicationService{

    @Autowired
    PublicationRepository publicationRepository;

    @Autowired
    CommentRepository commentRepository;

    @Override
    public Publication addPublication(Publication publication) {
        Timestamp date = new Timestamp(System.currentTimeMillis());
        publication.setDate(date);
        return publicationRepository.save(publication);
    }

    @Override
    public Publication updatePublication(Publication publication) {
        return publicationRepository.save(publication);
    }

    @Override
    public Set<Publication> getPublications() {
        return new LinkedHashSet<>(publicationRepository.findAllByOrderByIdDesc());
    }

    @Override
    public Publication getPublication(Long id) {
        return publicationRepository.findById(id).get();
    }

    @Override
    public Set<Publication> listPublicationsByUserId(Long id) {
        return new LinkedHashSet<>(publicationRepository.findByUser_Id(id));
    }

    @Override
    public void deletePublication(Long id) {
        Publication publication = publicationRepository.getById(id);
        for (Comment comment : publication.getComments()) {
            commentRepository.delete(comment);
        }
        publicationRepository.delete(publication);
    }
}
