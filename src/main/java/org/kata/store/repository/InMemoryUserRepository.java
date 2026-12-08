package org.kata.store.repository;

import java.util.HashMap;
import java.util.Map;

import org.kata.store.domain.User;

public class InMemoryUserRepository implements UserRepository{
    private Map<Integer, User> users = new HashMap<>();

    @Override
    public void save(User user) {
        users.put(user.getId(), user);   
    }

    @Override
    public boolean existsById(int id) {
        return users.containsKey(id);
    }
    
}
