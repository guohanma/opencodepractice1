package com.example.demo.controller;

import com.example.demo.model.ApiResponse;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ApiResponse<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ApiResponse.success(users);
    }

    @GetMapping("/user/{id}")
    public ApiResponse<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            return ApiResponse.success(user);
        }
        return ApiResponse.error("User not found");
    }

    @PostMapping("/user")
    public ApiResponse<User> createUser(@RequestBody User user) {
        User created = userService.createUser(user);
        return ApiResponse.success(created);
    }

    @PutMapping("/user")
    public ApiResponse<User> updateUser(@RequestBody User user) {
        User updated = userService.updateUser(user);
        if (updated != null) {
            return ApiResponse.success(updated);
        }
        return ApiResponse.error("User not found");
    }

    @DeleteMapping("/user/{id}")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ApiResponse.success("Delete success");
        }
        return ApiResponse.error("Delete failed");
    }
}