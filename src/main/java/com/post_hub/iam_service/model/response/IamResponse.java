package com.post_hub.iam_service.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

// класс оборачивает ответ сервиса в единый тип, чтобы контроллеры работали с единым форматом.
// универсальность достигается благодаря дженерикам, но также накладывается ограничение на сериализацию
public class IamResponse<P extends Serializable> implements Serializable {
    private String message;
    private P payload; // сами данные объекта
    private boolean success; // флаг сообщающий об успешности запроса

    public static <P extends Serializable> IamResponse<P> createSuccessful(P payload) {
        return new IamResponse<>(StringUtils.EMPTY, payload, true);
    }
}
