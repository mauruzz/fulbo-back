package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface RatingRepository extends JpaRepository<Rating,Long> {

    public Set<Rating> findByPlayerFrom (Long id);

    public Set<Rating> findByIdPlayerTo (Long id);

}
