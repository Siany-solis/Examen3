package Models;

import java.util.List;



    public class MP3 implements Reproductor {
        private String modelo;
        private List<Rola> listaRolas;

        public MP3(String modelo, List<Rola> listaRolas) {
            this.modelo = modelo;
            this.listaRolas = listaRolas;
        }

        @Override
        public void reproducir() {
            System.out.println("Reproduciendo en Models.MP3: " + modelo);
        }

        @Override
        public void imprimirDatos() {
            System.out.println("\n--- Models.insertarReproductor Models.MP3 ---");
            System.out.println("Modelo: " + modelo);
            for (Rola r : listaRolas) {
                System.out.println(r);
            }
        }

        @Override
        public List<Rola> getListaRolas() { return listaRolas; }

        @Override
        public void setListaRolas(List<Rola> rolas) { this.listaRolas = rolas; }
    }


