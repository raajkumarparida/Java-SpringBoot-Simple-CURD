package com.example.CRUD.controller;

import com.example.CRUD.model.userModel;
import com.example.CRUD.repository.userRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class userController {

    public final userRepository userRepository;


    public userController(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public userModel createUser(@RequestBody userModel userModel) {
        return userRepository.save(userModel);
    }

    @GetMapping
    public List<userModel> getAllUser() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public userModel getUserById(@PathVariable String id) {
        return userRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public userModel updateUserById(@PathVariable String id, @RequestBody userModel userModel) {
        userModel existingUser = userRepository.findById(id).orElse(null);
        if (existingUser != null) {
            existingUser.setName(userModel.getName());
            existingUser.setEmail(userModel.getEmail());
            return userRepository.save(existingUser);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable String id) {
        userRepository.deleteById(id);
        return "User Delete Successfully";
    }
}
