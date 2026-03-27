package com.app.trainingplanner.User.Service;

import com.app.trainingplanner.User.Dto.CreateUserRequest;
import com.app.trainingplanner.User.Entity.User;
import com.app.trainingplanner.User.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(CreateUserRequest req) {

        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("A user with this email already exists");
        }

        if(userRepository.existsByUserName(req.getUserName())) {
            throw new IllegalArgumentException("Username already exists");
        }

        User user = new User();
        user.setUserName(req.getUserName());
        user.setEmail(req.getEmail());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));

        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
}

