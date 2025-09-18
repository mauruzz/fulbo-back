package com.fulbo.backend.services;

import com.fulbo.backend.entities.Player;
import com.fulbo.backend.entities.User;
import com.fulbo.backend.repositories.PlayerRepository;
import com.fulbo.backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class PlayerServiceImpl implements PlayerService{

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Player addPlayer(Player player, Long userId) {
/*
        Player savedPlayer = playerRepository.save(player);

        System.out.println("PlayerServiceImpl addPlayer, datos de savedPlayer : " + savedPlayer);

*/
            Optional<User> savedUser = userRepository.findById(userId);
            System.out.println("PlayerServiceImpl addPlayer, datos de savedUser : " + savedUser.toString());





        User user = new User();
        System.out.println("PlayerServiceImpl addPlayer, datos de user : " + user);

        user.setId(userId);
        user.setPlayer(player);

        System.out.println("PlayerServiceImpl addPlayer, datos de savedUser : " + savedUser.toString());
        user.setPassword(savedUser.get().getPassword());
        user.setUsername(savedUser.get().getUsername());
        user.setName(savedUser.get().getName());
        user.setLastname(savedUser.get().getLastname());
        user.setTelephone(savedUser.get().getTelephone());
        user.setMail(savedUser.get().getMail());
/*
        userRepository.save(user);

        System.out.println("PlayerServiceImpl addPlayer, datos de user actualizados : " + user);
*/
        return userRepository.save(user).getPlayer();
    }

    @Override
    public Player updatePlayer(Player player) {
        return playerRepository.save(player);
    }

    @Override
    public Set<Player> getPlayers() {
        return new LinkedHashSet<>(playerRepository.findAll());
    }

    @Override
    public Player getPlayer(Long id) {
        return playerRepository.findById(id).get();
    }

    @Override
    public void deletePlayer(Long id) {

        User user = userRepository.findByPlayer_Id(id);
        user.setPlayer(null);
        userRepository.save(user);


        Player player = new Player();
        player.setId(id);
        playerRepository.delete(player);
    }
}