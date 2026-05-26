package com.example.demo.service;

import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public List<User> getUsersByDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }
    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
    @Transactional
    public void createUserAndPostWithTransaction(String name, String email, String title, String content, boolean makeError) {
        User user = new User(name, email);
        userRepository.save(user);

        if (makeError) {
            throw new RuntimeException("Упс! Сталася помилка під час транзакції. Робимо Rollback!");
        }

        Post post = new Post(title, content, user);
        postRepository.save(post);
    }
}