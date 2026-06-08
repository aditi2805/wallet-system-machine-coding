package com.aditi.wallet.repository;

import com.aditi.wallet.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    private final Map<Long, User> users = new HashMap<>();

    public void save(User user) {
        users.put(user.getId(), user);
    }

    public User findById(Long userId) {
        return users.get(userId);
    }
}