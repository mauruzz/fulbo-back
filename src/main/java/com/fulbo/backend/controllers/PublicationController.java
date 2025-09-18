package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Publication;
import com.fulbo.backend.services.PublicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PublicationController {

    @Autowired
    private PublicationService publicationService;

    @PostMapping("/publication/save")
    public ResponseEntity<Publication> savePublication (@RequestBody Publication publication){
        Publication publicationSaved = publicationService.addPublication(publication);
        return ResponseEntity.ok(publicationSaved);
    }

    @GetMapping("/publication/")
    public ResponseEntity<Set<Publication>> listPublications () {
        return ResponseEntity.ok(publicationService.getPublications());
    }

    @GetMapping("/publication/{id}")
    public Publication getPublicationById (@PathVariable("id") Long id) {
        return publicationService.getPublication(id);
    }

    @GetMapping("/publication/user/{id}")
    public ResponseEntity<?> listPublicationsByUserId (@PathVariable("id") Long id) {
        return ResponseEntity.ok(publicationService.listPublicationsByUserId(id));
    }

    @PutMapping("/publication/")
    public Publication updatePublication (@RequestBody Publication publication) {
        return publicationService.updatePublication(publication);
    }

    @DeleteMapping("/publication/{id}")
    public void deletePublication (@PathVariable("id") Long id) {
        publicationService.deletePublication(id);
    }

}
