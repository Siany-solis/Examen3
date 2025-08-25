package MethodFactory;
import Models.Reproductor;
import Models.MP3;
import Models.Rola;
import Models.CDplayer;
import Models.Streaming;

import java.util.List;

public class Creador {
    public static Reproductor crearReproductor(String tipo, String modelo, List<Rola> rolas) {
        switch (tipo.toLowerCase()) {
            case "mp3":
                return new MP3(modelo, rolas);
            case "cd":
                return new CDplayer(modelo, rolas);
            case "streaming":
                return new Streaming(modelo, rolas);
            default:
                throw new IllegalArgumentException("Tipo de reproductor no válido.");
        }
    }
}
