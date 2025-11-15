package com.user.details.service;

package com.user.details.service;

import com.user.details.model.User;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public List<User> getAllUsers() {
        return Arrays.asList(
            new User(1, "Alice", "Alice@gmail.com"),
            new User(2, "Bob", "Bob@gmail.com"),
            new User(3, "Charlie", "charlie@gmail.com")  
        );
    }
}