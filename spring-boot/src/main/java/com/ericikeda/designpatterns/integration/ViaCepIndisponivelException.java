package com.ericikeda.designpatterns.integration;

public class ViaCepIndisponivelException extends RuntimeException {
    public ViaCepIndisponivelException(String message) {
        super(message);
    }
}
