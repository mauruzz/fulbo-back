package com.fulbo.backend.repositories;

import com.fulbo.backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    public User findByUsername(String username);

    public User findByPlayer_Id (Long idPlayer);

}
