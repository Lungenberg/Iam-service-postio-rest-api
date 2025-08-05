package com.post_hub.iam_service.kafka.model.utils;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class UtilMessage implements Serializable {

    private Integer userId;
    private ActionType actionType;
    private PriorityType priorityType;
    private PostioService service;
    private String message;

}
// такая себе DTO модель, чтобы сообщения были структурированны и понятны