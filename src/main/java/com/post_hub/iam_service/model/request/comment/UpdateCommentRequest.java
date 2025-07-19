package com.post_hub.iam_service.model.request.comment;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UpdateCommentRequest implements Serializable {

    @NotNull(message = "Post ID cannot be null")
    private Integer postId;

    @NotNull(message = "Content field cannot be empty")
    private String message;
}
