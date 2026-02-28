package org.example.service;

import org.example.model.User;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest {

    private final UserRepository repository = new UserRepository();

    @Test
    void testUserFound(){

        User user = new User(1, "Utkarsh");
        repository.addUser(user);

        Optional<User> result = repository.findById(1);

        assertTrue(result.isPresent());
        assertEquals("Utkarsh", result.get().getName());
    }

    @Test
    void testUserNotFound(){

        Optional<User> result = repository.findById(99);
        assertFalse(result.isPresent());
    }
}
