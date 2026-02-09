package com.example.geminiassistant.service;

import com.example.geminiassistant.model.UserModel;
import com.example.geminiassistant.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository){
        this.repository=repository;
    }
    public UserModel addpromt(UserModel prompt){
        return repository.save(prompt);
    }
    public UserModel getprompt(String id){
        return repository.findById(id).get();
    }
}
