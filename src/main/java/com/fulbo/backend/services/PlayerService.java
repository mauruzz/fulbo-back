package com.fulbo.backend.services;

import com.fulbo.backend.entities.Player;

import java.util.Set;

public interface PlayerService {

    public Player addPlayer (Player player, Long userId);

    public Player updatePlayer (Player player);

    public Set<Player> getPlayers ();

    public Player getPlayer (Long id);

    public void deletePlayer (Long id);


}
