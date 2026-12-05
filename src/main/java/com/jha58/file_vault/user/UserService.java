package com.jha58.file_vault.user;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jha58.file_vault.exceptions.DuplicateResourceException;
import com.jha58.file_vault.exceptions.ResourceNotFoundException;
import com.jha58.file_vault.file.FileService;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private FileService fileService;
    
    public User createUser(User user) {
        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new DuplicateResourceException("Username already taken");
        }

        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        return userRepository.save(user);
    }

    public void deleteUser(Long id) throws IOException {        
        User user = userRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        fileService.deleteFilesByUser(user);
        userRepository.deleteById(id);

    }

    public List<UserResponse> getAllUsers() {
        List<UserResponse> users = userRepository.findAll()
            .stream()
            .map(UserResponse::from)
            .toList();
        
        return users; 
    }

}
