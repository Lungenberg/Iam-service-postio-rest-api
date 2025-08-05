package com.post_hub.iam_service.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.post_hub.iam_service.kafka.model.utils.PostioService;
import com.post_hub.iam_service.kafka.model.utils.UtilMessage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Slf4j
@Component
@Validated
@RequiredArgsConstructor
public class MessageProducer {

    private final ObjectMapper objectMapper;
    // для конвертации java объектов в json и наоборот

    private final KafkaTemplate<String, String> kafkaTemplate;
    // для отправки уведомлений в kafka топики

    @Value(value = "${additional.kafka.topic.iam.service.logs}")
    // имя кафка топика, которому будут отправляться логи

    private String logsOutTopic;

    @Value(value = "${kafka.enabled}")
    private boolean isKafkaEnabled;

    public void sendLogs(@NotNull @Valid UtilMessage message) {

        if (!isKafkaEnabled) {
            log.trace("Kafka is not enabled. Message will not be placed in iam_logs topic [message={}]", message);
            return;
        }

        try {
            message.setService(PostioService.IAM_SERVICE); // добавляем информацию от какого сервиса пришло сообщение
            String messageJson = objectMapper.writeValueAsString(message); // превращаем объект в json
            log.debug("Sending message to Kafka: {}", messageJson); // логируем
            kafkaTemplate.send(logsOutTopic, messageJson).get(); // отправляет сообщение в указанный топик
            log.debug("Kafka {} message sent. Topic: '{}', message: '{}'", message.getActionType(), logsOutTopic, messageJson);
        } catch (Exception cause) {
            log.error("Kafka message did not send", cause);
        }
    }
}
// класс - отправитель kafka сообщений
