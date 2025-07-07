package com.post_hub.iam_service.model.constants;

// перечисление во избежание хардкодинга и его имплементирование в логирование
public enum ApiErrorMessage {
    POST_NOT_FOUND_BY_ID("Post with ID: %s was not found"),
    POST_ALREADY_EXISTS("Post with Title: %s already exists"),
    USER_NOT_FOUND_BY_ID("User with ID: %s was not found"),
    USERNAME_ALREADY_EXISTS("User with ID: %s already exists"),
    EMAIL_ALREADY_EXISTS("Email with ID: %s already exists"),
    USER_ROLE_NOT_FOUND("Role with ID: %s was not found"),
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
