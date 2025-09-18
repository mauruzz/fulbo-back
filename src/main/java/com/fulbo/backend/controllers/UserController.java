package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.Role;
import com.fulbo.backend.entities.User;
import com.fulbo.backend.entities.UserRole;
import com.fulbo.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @PostMapping("/user/save")
    public User saveUser(@RequestBody User user) throws Exception{

        user.setPassword(this.bCryptPasswordEncoder.encode(user.getPassword()));

        Set<UserRole> roles = new HashSet<>();

        //-------Creo User con Role fijo en "USER_PLAYER"
        Role role = new Role();
            role.setId(2L);
            role.setName("ROLE_PLAYER");

        UserRole userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(role);

        roles.add(userRole);

        return userService.saveUser(user, roles);
    }

    @PutMapping("/user/")
    public User updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @GetMapping("/user/{userName}")
    public User getUser(@PathVariable("userName") String userName) {
        return userService.getUserByUsername(userName);
    }

    @GetMapping("/user/id/{userId}")
    public User getUserById(@PathVariable("userId") Long userId) {
        return userService.getUserById(userId);
    }

    @GetMapping("/user/")
    public ResponseEntity<?> getUser () {
        return ResponseEntity.ok(userService.getUsers());
    }

    @DeleteMapping("/user/{userId}")
    public void deleteUser(@PathVariable("userId") String userId) {
        userService.deleteUser(Long.valueOf(userId));
    }
}
