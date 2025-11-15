package com.user.details.service;

import com.user.details.model.User;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public List<User> getAllUsers() {
        return Arrays.asList(
            new User(1, "Alice", "alice@gmail.com", "7859468520"),
            new User(2, "Bob", "bob@gmail.com", "7859412200"),
            new User(3, "Charlie", "charlie@gmail.com", "9146468520")  
        );
    }
}