package com.security.JWTSecurityLearnYoutbe.service;

import com.security.JWTSecurityLearnYoutbe.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private List<User> store = new ArrayList<>();

    public UserService(){
        store.add(new User(UUID.randomUUID().toString(),"mayank","mayank"));
        store.add(new User(UUID.randomUUID().toString(),"xyz","xyz"));
        store.add(new User(UUID.randomUUID().toString(),"Rahul","Rahul"));
    }
    public List<User> getUser(){
        return this.store;
    }
}
