package com.fulbo.backend.services;

import com.fulbo.backend.entities.Rating;
import com.fulbo.backend.repositories.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class RatingServiceImpl implements RatingService{

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public Rating addRating(Rating rating) {
        Timestamp date = new Timestamp(System.currentTimeMillis());
        rating.setDate(date);
        return ratingRepository.save(rating);
    }

    @Override
    public Set<Rating> getRatings() {
        return new LinkedHashSet<>(ratingRepository.findAll());
    }

    @Override
    public Rating getRating(Long id) {
        return ratingRepository.findById(id).get();
    }

    @Override
    public Set<Rating> listRatingsByPlayerFrom(Long id) {
        return new LinkedHashSet<>(ratingRepository.findByPlayerFrom(id));
    }

    @Override
    public Set<Rating> listRatingsByPlayerToId(Long id) {
        return new LinkedHashSet<>(ratingRepository.findByIdPlayerTo(id));
    }

    @Override
    public Rating updateRating(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public void deleteRating(Long id) {
        Rating rating = new Rating();
        rating.setId(id);
        ratingRepository.delete(rating);
    }
}