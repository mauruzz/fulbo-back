package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Player;
import com.fulbo.backend.entities.Rating;
import com.fulbo.backend.services.PlayerService;
import com.fulbo.backend.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @Autowired
    private PlayerService playerService;

    @PostMapping("/rating/save")
    public ResponseEntity<Rating> saveRating (@RequestBody Rating rating) {
        return ResponseEntity.ok(ratingService.addRating(rating));
    }

    @PutMapping("/rating/")
    public ResponseEntity<Rating> updateRating (@RequestBody Rating rating) {
        return ResponseEntity.ok(ratingService.updateRating(rating));
    }

    @GetMapping("/rating/")
    public ResponseEntity<?> getRatings () {
        return ResponseEntity.ok(ratingService.getRatings());
    }

    @GetMapping("/rating/{id}")
    public Rating getRatingById (@PathVariable("id") Long id) {
        return ratingService.getRating(id);
    }


    /*
        Listo los Ratings por Player, creador de la calificación
     */
    @GetMapping("/rating/player/from/{id}")
    public ResponseEntity<?> listRatingsFromPlayer(@PathVariable("id") Long id) {
        Player player = playerService.getPlayer(id);
        Set<Rating> ratings = player.getRatings();
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/rating/player/to/{id}")
    public Set<Rating> listRatingsByPlayerToId (@PathVariable("id") Long id) {
        return ratingService.listRatingsByPlayerToId(id);
    }

    @DeleteMapping("/rating/{id}")
    public void deleteRating (@PathVariable("id") Long id) {
        ratingService.deleteRating(id);
    }

}