package com.app.trainingplanner.User.Mapper;

import com.app.trainingplanner.User.Dto.UserResponse;
import com.app.trainingplanner.User.Dto.ListUsersResponse;
import com.app.trainingplanner.User.Entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    public UserResponse toResponse(User entity) {

        UserResponse dto = new UserResponse();
        dto.setId(entity.getId());
        dto.setUserName(entity.getUserName());
        dto.setEmail(entity.getEmail());

        return dto;
    }

    public ListUsersResponse toResponseList(User entity) {
        ListUsersResponse dto = new ListUsersResponse();
        dto.setEmail(entity.getEmail());
        dto.setUserName(entity.getUserName());

        return dto;
    }

    public List<ListUsersResponse> toResponseList(List<User> users) {
        return users.stream().map(this::toResponseList).toList();
    }
}
