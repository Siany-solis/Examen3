package Models;

import java.io.Serializable;
import java.util.List;

public interface Reproductor extends Serializable {
    void reproducir();
    void imprimirDatos();
    List<Rola> getListaRolas();
    void setListaRolas(List<Rola> rolas);
}
