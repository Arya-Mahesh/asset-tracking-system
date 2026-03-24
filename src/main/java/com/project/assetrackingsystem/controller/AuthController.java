package com.project.assetrackingsystem.controller;

import com.project.assetrackingsystem.Model.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody User user){
        return "Login Successful";
    }

    @PostMapping("/logout")
    public String logout(){
        return "Logout Successful";
    }

}
