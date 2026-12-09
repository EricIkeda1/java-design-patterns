package com.ericikeda.designpatterns.structural.facade;

/**
 * Facade simplifica a interação com vários subsistemas.
 * O cliente chama poucos métodos e não precisa coordenar cada componente.
 */
public class HomeTheaterFacade {

    private final AudioSystem audioSystem;
    private final Projector projector;
    private final StreamingPlayer streamingPlayer;

    public HomeTheaterFacade(
            AudioSystem audioSystem,
            Projector projector,
            StreamingPlayer streamingPlayer
    ) {
        this.audioSystem = audioSystem;
        this.projector = projector;
        this.streamingPlayer = streamingPlayer;
    }

    public String watchMovie(String title) {
        return String.join("\n",
                projector.turnOn(),
                projector.selectInput("HDMI"),
                audioSystem.turnOn(),
                audioSystem.setVolume(35),
                streamingPlayer.play(title)
        );
    }

    public String endMovie() {
        return String.join("\n",
                streamingPlayer.stop(),
                projector.turnOff(),
                audioSystem.turnOff()
        );
    }
}
