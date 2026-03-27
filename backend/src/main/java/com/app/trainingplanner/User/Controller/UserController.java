package com.app.trainingplanner.User.Controller;

import com.app.trainingplanner.User.Dto.CreateUserRequest;
import com.app.trainingplanner.User.Dto.UserResponse;
import com.app.trainingplanner.User.Dto.ListUsersResponse;
import com.app.trainingplanner.User.Entity.User;
import com.app.trainingplanner.User.Mapper.UserMapper;
import com.app.trainingplanner.User.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public UserResponse addUser(@RequestBody CreateUserRequest request) {
        User saved = userService.createUser(request);
        return userMapper.toResponse(saved);
    }

    @GetMapping("/users")
    public List<ListUsersResponse> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return userMapper.toResponseList(users);
    }
}

