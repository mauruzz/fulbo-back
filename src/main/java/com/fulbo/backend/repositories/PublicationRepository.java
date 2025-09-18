package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.Publication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface PublicationRepository extends JpaRepository<Publication,Long> {

    public Set<Publication> findByUser_Id (Long id);

    public Set<Publication> findAllByOrderByIdDesc ();
}
