package com.fulbo.backend.services;

import com.fulbo.backend.entities.User;
import com.fulbo.backend.entities.UserRole;

import java.util.Set;

public interface UserService {

    public User saveUser (User user, Set<UserRole> userRole) throws Exception;

    public User updateUser (User user);

    public User getUserByUsername (String userName);

    public User getUserById (Long id);

    public Set<User> getUsers ();

    public void deleteUser (Long id);
}


