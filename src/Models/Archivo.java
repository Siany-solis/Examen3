package Models;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Archivo {
    public static String guardar(Reproductor r, String usuario) throws IOException {
        String basePath = "D:\\prg2\\exa2\\";
        String fecha = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String folderPath = basePath + fecha;
        new File(folderPath).mkdirs();

        String nombreArchivo = UUID.randomUUID().toString().replace("-", "").substring(0, 12) + ".dat";
        String rutaCompleta = folderPath + "\\" + nombreArchivo;

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaCompleta))) {
            oos.writeObject(r);
        }
        return rutaCompleta;
    }

    public static Reproductor cargar(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (Reproductor) ois.readObject();
        }
    }
}

