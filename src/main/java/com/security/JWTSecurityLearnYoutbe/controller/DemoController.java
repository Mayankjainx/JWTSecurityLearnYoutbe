package com.security.JWTSecurityLearnYoutbe.controller;

import com.security.JWTSecurityLearnYoutbe.model.User;
import com.security.JWTSecurityLearnYoutbe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/home")
public class DemoController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getUsers(){
        return this.userService.getUser();
    }
}
