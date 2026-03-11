package com.palak.inventorysystem.service;

import com.palak.inventorysystem.entity.User;
import com.palak.inventorysystem.repository.UserRepository;
import com.palak.inventorysystem.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public User registerUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String login(String email, String password){

        Optional<User> userOptional = userRepository.findByEmail(email);

        if(userOptional.isPresent()){

            User user = userOptional.get();

            if(passwordEncoder.matches(password, user.getPassword())){
                return jwtUtil.generateToken(user.getEmail());
            }
        }

        return "Invalid Email or Password";
    }
}