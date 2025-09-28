package com.example.openapidemo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final Map<Integer, String> users = new HashMap<>();

    // CREATE
    @PostMapping
    public String createUser(@RequestParam String name) {
        int id = users.size() + 1;
        users.put(id, name);
        return "✅ User created with ID: " + id;
    }

    // READ
    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        return users.getOrDefault(id, "❌ User not found");
    }

    // LIST ALL
    @GetMapping
    public Map<Integer, String> getAllUsers() {
        return users;
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestParam String name) {
        if (users.containsKey(id)) {
            users.put(id, name);
            return "✅ User updated: " + id;
        }
        return "❌ User not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        return users.remove(id) != null ? "✅ User deleted: " + id : "❌ User not found";
    }
}
