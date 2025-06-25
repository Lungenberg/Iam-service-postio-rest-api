package com.post_hub.iam_service.model.exception;

public class DataExistException extends RuntimeException {

    public DataExistException() {
        super();
    }
    // приватный конструктор

    public DataExistException(String message) {
        super(message);
    }
}