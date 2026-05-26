package com.example.demo.controller;

import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/users/search")
    public List<User> getUsersByName(@RequestParam String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/users/email")
    public List<User> getUsersByDomain(@RequestParam String domain) {
        return userService.getUsersByDomain(domain);
    }

    @GetMapping("/users/{id}/posts")
    public List<Post> getPostsByUserId(@PathVariable Long id) {
        return userService.getPostsByUserId(id);
    }

    @GetMapping("/transaction-test")
    public String testTransaction(@RequestParam boolean error) {
        try {
            userService.createUserAndPostWithTransaction(
                    "TestUser",
                    "test@gmail.com",
                    "My First Post",
                    "Hello World!",
                    error
            );
            return "Успішно! Користувач та пост створені в базі даних.";
        } catch (Exception e) {
            return "Сталася помилка: " + e.getMessage() + ". Перевір консоль IDEA — відбувся ROLLBACK, дані не збереглися!";
        }
    }
}