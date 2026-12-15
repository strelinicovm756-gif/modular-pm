package com.example.modularpm.controller;

import com.example.modularpm.repository.UserRepository;
import com.example.modularpm.service.UserService;

public class UserController {

    private final UserService userService;

    public  UserController(UserService userService){
        this.userService = userService;
    }


}
