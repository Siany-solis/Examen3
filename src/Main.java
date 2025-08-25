// =================================================================
//  University..: Universidad Tecnica Nacional
//  Campus..: Sede del Pacifico
//  Career..: Ingenieria en Tecnologias de Información
//  Course..: Programación I
//  Teacher..: Jorge Ruiz ( york)
//  Student..:
//  Siany solis barboza
// ==================================================================
import MethodFactory.Creador;
import Models.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Qué deseas hacer?");
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Registrarse");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        String usuario;
        String password;
        int usuarioId = -1;

        switch (opcion) {
            case 1:
                System.out.print("Usuario: ");
                usuario = sc.nextLine();
                System.out.print("Contraseña: ");
                password = sc.nextLine();

                usuarioId = autentificacion.autenticarUsuario(usuario, password);
                if (usuarioId == -1) {
                    System.out.println("Usuario no encontrado. Regístralo primero.");
                    return;
                }
                System.out.println("Bienvenido, " + usuario);
                break;

            case 2:
                System.out.print("Elige tu nuevo usuario: ");
                usuario = sc.nextLine();
                System.out.print("Elige tu contraseña: ");
                password = sc.nextLine();

                usuarioId = autentificacion.registrarUsuario(usuario, password); // <-- CAMBIO
                if (usuarioId == -1) {
                    System.out.println("No se pudo registrar el usuario.");
                    return;
                }
                System.out.println("Usuario registrado correctamente. Bienvenido, " + usuario);
                break;


            default:
                System.out.println("Opción inválida.");
                return;
        }

        System.out.println("Elige el tipo de reproductor: mp3 / cd / streaming");
        String tipo = sc.nextLine();

        List<Rola> rolas = Rolassinteticas.generarRolas(5);
        Reproductor reproductor = Creador.crearReproductor(tipo, "Modelo", rolas);

        try {

            String ruta = Archivo.guardar(reproductor, "usuario");
            insertarReproductor.registrarReproductor(tipo, ruta, usuarioId);
            reproductor.imprimirDatos();
        } catch (Exception e) {
            System.err.println("Error guardando reproductor: " + e.getMessage());
        }
    }
}

