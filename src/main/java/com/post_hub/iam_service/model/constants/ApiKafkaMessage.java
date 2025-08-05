package com.post_hub.iam_service.model.constants;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)

public enum ApiKafkaMessage {

    USER_CREATED("User '%s' was successfully created with ID: %s"),
    USER_UPDATED("User '%s' was successfully updated"),
    USER_DELETED("User '%s' was successfully deleted"),
    POST_CREATED("Post was created by userId: %s, postId: %s"),
    POST_UPDATED("Post with ID: '%s', was successfully updated by userId: %s"),
    POST_DELETED("Post with ID: '%s', was successfully deleted by userId: %s"),
    COMMENT_CREATED("Comment was created by userId: %s, commentId: %s"),
    COMMENT_UPDATED("Comment: '%s' with ID: %s, was successfully updated by userId: %s"),
    COMMENT_DELETED("Comment: '%s' with ID: %s, was successfully deleted by userId: %s"),
    ;

    private final String value;

    public String getMessage(Object... args) {
        return String.format(value, args);
    }
}
