package org.example.service;

import org.example.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {

    private Map<Integer, User> users = new HashMap<>();

    public void addUser(User user){
        users.put(user.getId(), user);
    }

    public Optional<User> findById(int id){
        return Optional.ofNullable(users.get(id));
    }
}
