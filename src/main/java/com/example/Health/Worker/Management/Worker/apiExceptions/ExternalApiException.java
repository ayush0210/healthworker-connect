package com.example.Health.Worker.Management.Worker.apiExceptions;

public class ExternalApiException extends RuntimeException {
    public ExternalApiException(String Message) {
        super(Message);
    }
}
