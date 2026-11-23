package com.jha58.file_vault.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.jha58.file_vault.user.UserResponse;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResponse register (@RequestBody User user) {
        userService.createUser(user);
        return UserResponse.from(user);
    }
}
