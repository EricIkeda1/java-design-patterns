package com.ericikeda.designpatterns.structural.facade;

public class AudioSystem {

    public String turnOn() {
        return "Sistema de áudio ligado";
    }

    public String setVolume(int volume) {
        if (volume < 0 || volume > 100) {
            throw new IllegalArgumentException("O volume deve estar entre 0 e 100.");
        }
        return "Volume ajustado para " + volume;
    }

    public String turnOff() {
        return "Sistema de áudio desligado";
    }
}
