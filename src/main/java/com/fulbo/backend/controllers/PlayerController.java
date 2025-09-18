package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Player;
import com.fulbo.backend.services.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @PostMapping("/player/save/user/{id}")
    public ResponseEntity<Player> savePlayer (@RequestBody Player player, @PathVariable("id") Long id) {

        System.out.println("PlayerController savePlayer, datos player :");
        System.out.println("player id : " + player.getId());

        return ResponseEntity.ok(playerService.addPlayer(player, id));

    }

    @PutMapping("/player/")
    public ResponseEntity<Player> updatePlayer (@RequestBody Player player) {
        return ResponseEntity.ok(playerService.updatePlayer(player));
    }

    @GetMapping("/player/")
    public ResponseEntity<?> getPlayers () {
        return ResponseEntity.ok(playerService.getPlayers());
    }

    @GetMapping("/player/{id}")
    public Player getPlayerById (@PathVariable("id") Long id) {
        return playerService.getPlayer(id);
    }

    @DeleteMapping("/player/{id}")
    public void deletePlayer (@PathVariable("id") Long id) {
        playerService.deletePlayer(id);
    }

}