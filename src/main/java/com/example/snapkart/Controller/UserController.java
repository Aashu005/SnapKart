package com.example.snapkart.Controller;

import com.example.snapkart.Model.User;
import com.example.snapkart.Repository.UserRepository;
import com.example.snapkart.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public User login(@RequestParam String email, @RequestParam String password) {
        return userService.login(email, password);
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAllUsers();
    }
}
