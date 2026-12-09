package com.ericikeda.designpatterns.structural.facade;

public class Projector {

    public String turnOn() {
        return "Projetor ligado";
    }

    public String selectInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("A entrada de vídeo é obrigatória.");
        }
        return "Entrada selecionada: " + input;
    }

    public String turnOff() {
        return "Projetor desligado";
    }
}
