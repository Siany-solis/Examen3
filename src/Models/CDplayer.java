package Models;

import java.util.List;

public class CDplayer implements Reproductor {
    private String modelo;
    private List<Rola> listaRolas;

    public CDplayer(String modelo, List<Rola> listaRolas) {
        this.modelo = modelo;
        this.listaRolas = listaRolas;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo en CD Player: " + modelo);
    }

    @Override
    public void imprimirDatos() {
        System.out.println("\n--- Models.insertarReproductor CD Player ---");
        System.out.println("Modelo: " + modelo);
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
