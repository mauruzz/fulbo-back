package com.fulbo.backend.services;

import com.fulbo.backend.entities.Publication;

import java.util.Set;

public interface PublicationService {

    Publication addPublication (Publication publication);

    Set<Publication> getPublications ();

    Publication getPublication (Long id);

    Set<Publication> listPublicationsByUserId (Long id);

    Publication updatePublication (Publication publication);

    void deletePublication (Long id);

}
