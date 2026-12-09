package com.ericikeda.designpatterns.structural.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class HomeTheaterFacadeTest {

    private HomeTheaterFacade createFacade() {
        return new HomeTheaterFacade(
                new AudioSystem(),
                new Projector(),
                new StreamingPlayer()
        );
    }

    @Test
    void shouldStartMovieWithOneFacadeCall() {
        String result = createFacade().watchMovie("Interestelar");

        assertTrue(result.contains("Projetor ligado"));
        assertTrue(result.contains("Sistema de áudio ligado"));
        assertTrue(result.contains("Reproduzindo: Interestelar"));
    }

    @Test
    void shouldEndMovieWithOneFacadeCall() {
        String result = createFacade().endMovie();

        assertTrue(result.contains("Reprodução encerrada"));
        assertTrue(result.contains("Projetor desligado"));
        assertTrue(result.contains("Sistema de áudio desligado"));
    }
}
