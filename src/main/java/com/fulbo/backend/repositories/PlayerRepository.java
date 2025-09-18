package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player,Long> {



}
