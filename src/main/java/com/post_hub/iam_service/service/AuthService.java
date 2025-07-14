package com.post_hub.iam_service.service;

import com.post_hub.iam_service.model.request.user.LoginRequest;
import com.post_hub.iam_service.model.dto.user.UserProfileDTO;
import com.post_hub.iam_service.model.request.user.RegistrationUserRequest;
import com.post_hub.iam_service.model.response.IamResponse;

public interface AuthService {

    IamResponse<UserProfileDTO> login(LoginRequest request);
    // точка входа для логина
    // возвращает UserProfileDTO с токеном

    IamResponse<UserProfileDTO> refreshAccessToken(String refreshToken);
    // метод позволяет юзеру получить новый access токен без ввода логина, если у него уже имеется валидный refresh токен

    IamResponse<UserProfileDTO> registerUser(RegistrationUserRequest request);
    // принимает объект с данными нового пользователя
}
