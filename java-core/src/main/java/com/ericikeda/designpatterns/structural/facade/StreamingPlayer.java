package com.ericikeda.designpatterns.structural.facade;

public class StreamingPlayer {

    public String play(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("O título não pode estar vazio.");
        }
        return "Reproduzindo: " + title;
    }

    public String stop() {
        return "Reprodução encerrada";
    }
}
