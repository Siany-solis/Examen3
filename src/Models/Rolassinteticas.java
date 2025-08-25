package Models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rolassinteticas {
    private static final String[] ARTISTAS = {
            "Queen",
            "Bad Bunny",
            "Shakira",
            "Metallica",
            "Adele",
            "Miloj"
    };

    private static final String[] DISCOS = {
            "Greatest Hits",
            "Un Verano Sin Ti",
            "Laundry Service",
            "Black Album",
            "21",
            "Sueños del Ayer"
    };

    private static final String[] CANCIONES = {
            "Intro",
            "Dreams",
            "Latidos",
            "Horizonte",
            "Estrella Fugaz",
            "Sombras en la Noche",
            "Luz Eterna",
            "Amanecer",
            "Sin Fin",
            "Recuerdos"
    };
    public static List<Rola> generarRolas(int cantidad) {
        Random rnd = new Random();
        List<Rola> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            String artista = ARTISTAS[rnd.nextInt(ARTISTAS.length)];
            String disco = DISCOS[rnd.nextInt(DISCOS.length)];
            String nombre = CANCIONES[rnd.nextInt(CANCIONES.length)] + " " + (i + 1);
            double duracion = 2.5 + rnd.nextDouble() * 3.0;
            lista.add(new Rola(artista, disco, nombre, Math.round(duracion * 100.0) / 100.0));
        }
        return lista;
    }
}
