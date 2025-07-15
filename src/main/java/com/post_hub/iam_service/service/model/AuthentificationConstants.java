package com.post_hub.iam_service.service.model;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AuthentificationConstants {
    public static final String USER_ID = "userId";
    public static final String USERNAME = "username";
    public static final String USER_EMAIL = "email";
    public static final String USER_REGISTRATION_STATUS = "userRegistrationStatus";
    public static final String LAST_UPDATE = "lastUpdate";
    public static final String ROLE = "roles";
}
// статический класс с константами, которые используются в JWT при создании токенов
