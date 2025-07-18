package com.post_hub.iam_service.model.constants;

// перечисление во избежание хардкодинга и его имплементирование в логирование
public enum ApiErrorMessage {

    POST_NOT_FOUND_BY_ID("Post with ID: %s was not found"),
    POST_ALREADY_EXISTS("Post with Title: %s already exists"),
    USER_NOT_FOUND_BY_ID("User with ID: %s was not found"),
    USERNAME_ALREADY_EXISTS("User with ID: %s already exists"),
    EMAIL_ALREADY_EXISTS("Email with ID: %s already exists"),
    EMAIL_NOT_FOUND("Email: %s was not found"),
    USER_ROLE_NOT_FOUND("Role with ID: %s was not found"),
    USERNAME_NOT_FOUND("User with ID: %s was not found"),
    COMMENT_NOT_FOUND_BY_ID("Comment with ID: %s was not found"),

    ERROR_DURING_JWT_PROCESSING("An unexpected error occurred during JWT processing."),
    TOKEN_EXPIRED("Token has expired."),
    UNEXPECTED_ERROR_OCCURRED("An unexpected error occurred. Please, try later."),
    INVALID_TOKEN_SIGNATURE("Invalid token signature"),

    AUTHENTICATION_FAILED_FOR_USER("Authentication failed for user: {}. "),
    INVALID_USER_OR_PASSWORD("Invalid email or password. Try again"),
    INVALID_USER_REGISTRATION_STATUS("Invalid user registration status: %s. "),
    NOT_FOUND_REFRESH_TOKEN("Refresh token not found."),

    MISMATCH_PASSWORDS("Password does not match"),
    INVALID_PASSWORD("Invalid password. It must contain: "
            + "length at least " + ApiConstants.REQUIRED_MIN_PASSWORD_LENGTH + ", including "
            + ApiConstants.REQUIRED_MIN_LETTERS_NUMBER_EVERY_CASE_IN_PASSWORD + " letter(s) in upper and lower cases, "
            + ApiConstants.REQUIRED_MIN_CHARACTERS_NUMBER_IN_PASSWORD + " character(s), "
            + ApiConstants.REQUIRED_MIN_DIGITS_NUMBER_IN_PASSWORD + " digit(s). "),

    HAVE_NO_ACCESS("You dont have the necessary permission to access this resource"),
    ;

    private final String message;

    private ApiErrorMessage(String message) {
        this.message = message;
    }
    // приватный конструктор (аналог @AllArgsConstructor(access = PRIVATE))

    public String getMessage() {
        return message;
    }
    // возвращает сообщение шаблон в сыром варианте

    public String getMessage(Object... args) {
        return String.format(message, args);
    }
    // форматирует шаблон, посдтавляя значения
}
