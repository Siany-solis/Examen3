package Models;

import java.util.List;

public class Streaming implements Reproductor {
    private String plataforma; // Ej: Spotify, YouTube Music
    private List<Rola> listaRolas;

    public Streaming(String plataforma, List<Rola> listaRolas) {
        this.plataforma = plataforma;
        this.listaRolas = listaRolas;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo en plataforma de Models.Streaming: " + plataforma);
    }

    @Override
    public void imprimirDatos() {
        System.out.println("\n--- Models.insertarReproductor Models.Streaming ---");
        System.out.println("Plataforma: " + plataforma);
        for (Rola r : listaRolas) {
            System.out.println(r);
        }
    }

    @Override
    public List<Rola> getListaRolas() {
        return listaRolas;
    }

    @Override
    public void setListaRolas(List<Rola> rolas) {
        this.listaRolas = rolas;
    }
}