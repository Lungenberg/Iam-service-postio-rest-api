package com.post_hub.iam_service.model.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class NewUserRequest {

    @NotBlank(message = "Username field cannot be empty")
    @Size(max = 30)
    private String username;

    @NotBlank(message = "Password field cannot be empty")
    @Size(max = 50)
    private String password;

    @NotBlank(message = "Email field cannot be empty")
    @Size(max = 50)
    private String email;
}

// запрос на создание нового пользователя по username, password и email
