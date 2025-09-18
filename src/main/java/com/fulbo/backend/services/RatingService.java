package com.fulbo.backend.services;

import com.fulbo.backend.entities.Rating;

import java.util.Set;

public interface RatingService {

    Rating addRating (Rating rating);

    Set<Rating> getRatings ();

    Rating getRating (Long id);

    Set<Rating> listRatingsByPlayerFrom (Long id);

    Set<Rating> listRatingsByPlayerToId (Long id);

    Rating updateRating (Rating rating);

    void deleteRating (Long id);

}
