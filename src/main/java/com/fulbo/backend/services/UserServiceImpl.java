package com.fulbo.backend.services;

import com.fulbo.backend.entities.User;
import com.fulbo.backend.entities.UserRole;
import com.fulbo.backend.exceptions.UserFoundException;
import com.fulbo.backend.repositories.PlayerRepository;
import com.fulbo.backend.repositories.RoleRepository;
import com.fulbo.backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PlayerRepository playerRepository;


    @Override
    public User saveUser(User user, Set<UserRole> userRoles) throws Exception {
        User localUser = userRepository.findByUsername(user.getUsername());
        if(localUser != null){
            System.out.println("El usuario ya existe.");
            throw new UserFoundException("El usuario ya existe.");
        } else {
            for (UserRole userRole: userRoles) {
                roleRepository.save(userRole.getRole());
            }
            user.getUserRoles().addAll(userRoles);
            localUser = userRepository.save(user);
        }
        return localUser;
    }

    @Override
    public User updateUser (User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserByUsername(String userName) {
        return userRepository.findByUsername(userName);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).get();
    }

    @Override
    public Set<User> getUsers() {
        return new LinkedHashSet<>(userRepository.findAll());
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
