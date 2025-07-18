package com.post_hub.iam_service.model.constants;

// перечисление во избежание хардкодинга и его имплементирование в логирование
public enum ApiLogMessage {

    POST_INFO_BY_ID("Receiving post with ID: {}"),
    NAME_OF_CURRENT_METHOD("Current method: {}"),
    ;

    private final String value;

    private ApiLogMessage(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
    // геттер для доступа к шаблону
}
