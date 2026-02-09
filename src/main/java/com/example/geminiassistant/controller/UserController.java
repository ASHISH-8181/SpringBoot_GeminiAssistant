package com.example.geminiassistant.controller;

import com.example.geminiassistant.model.UserModel;
import com.example.geminiassistant.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserService service;

    public UserController(UserService service){
        this.service=service;
    }
    @PostMapping("/prompt")

    public UserModel addprompt(@RequestBody UserModel prompt){
        return service.addpromt(prompt);

    }
    @GetMapping("/prompt/{id}")
    public UserModel getprompt(@PathVariable String id){
        return service.getprompt(id);
    }
}
