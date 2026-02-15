package com.prodigy.task1.service;

import com.prodigy.task1.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final Map<UUID, User> userStore = new HashMap<>();

    // Create user
    public User createUser(User user) {
        UUID id = UUID.randomUUID();
        user.setId(id);
        userStore.put(id, user);
        return user;
    }

    // Get all users
    public Collection<User> getAllUsers() {
        return userStore.values();
    }

    // Get user by ID
    public User getUserById(UUID id) {
        return userStore.get(id);
    }

    // Update user
    public User updateUser(UUID id, User updatedUser) {
        User existingUser = userStore.get(id);
        if (existingUser == null) {
            return null;
        }
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setAge(updatedUser.getAge());
        return existingUser;
    }

    // Delete user
    public boolean deleteUser(UUID id) {
        return userStore.remove(id) != null;
    }
}