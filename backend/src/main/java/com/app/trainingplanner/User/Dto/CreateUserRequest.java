package com.app.trainingplanner.User.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateUserRequest {

    @NotBlank
    private String userName;

    @NotBlank @Email
    private String email;

    @NotBlank
    private String password;

}
