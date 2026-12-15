package com.example.modularpm.service;

import com.example.modularpm.model.User;
import com.example.modularpm.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
            return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return  userRepository.findById(id);
    }

    public User createUser(User user){
        if (userRepository.existsByEmail((user.getEmail()))){
            throw new IllegalArgumentException("Email already in use");
        }
        return userRepository.save(user);
    }




}
