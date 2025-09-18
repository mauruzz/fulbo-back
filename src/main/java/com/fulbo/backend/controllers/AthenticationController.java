package com.fulbo.backend.controllers;

import com.fulbo.backend.entities.JwtRequest;
import com.fulbo.backend.entities.JwtResponse;
import com.fulbo.backend.entities.User;
import com.fulbo.backend.exceptions.UserNotFoundException;
import com.fulbo.backend.security.JwtUtils;
import com.fulbo.backend.services.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@CrossOrigin(origins = "*")
public class AthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/generate-token")
    public ResponseEntity<?> generateToken (@RequestBody JwtRequest jwtRequest) throws Exception {

        System.out.println("AuthenticationController generateToken " + jwtRequest.getUsername() +" "+ jwtRequest.getPassword());

        try {
            authenticate(jwtRequest.getUsername(), jwtRequest.getPassword());
        } catch (UserNotFoundException exception) {
            exception.printStackTrace();
            throw new Exception("Usuario no encontrado");
        }

        System.out.println("AuthenticationController  username " + jwtRequest.getUsername());

        UserDetails userDetails = this.userDetailsService.loadUserByUsername(jwtRequest.getUsername());

        System.out.println("AuthenticationController  username "+ userDetails.getUsername() + " password " + userDetails.getPassword());

        String token = this.jwtUtils.generateToken(userDetails);

        System.out.println("AuthenticationController token " + token);

        return  ResponseEntity.ok(new JwtResponse(token));

    }

    private void authenticate (String username, String password) throws Exception{
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (DisabledException disabledException) {
            throw new Exception("Usuario deshabilitado " + disabledException.getMessage());
        } catch (BadCredentialsException badCredentialsException) {
            throw new Exception("Credenciales invalidas " + badCredentialsException.getMessage());
        }
    }

    @GetMapping("/current-user")
    public User getCurrentUser (Principal principal) {
        return (User) this.userDetailsService.loadUserByUsername(principal.getName());
    }
}
