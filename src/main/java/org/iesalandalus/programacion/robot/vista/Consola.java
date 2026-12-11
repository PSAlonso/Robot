package org.iesalandalus.programacion.robot.vista;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.utilidades.Entrada;

import java.util.Scanner;

public class Consola {
    private static final Scanner scanner = new Scanner(System.in);

    private Consola() {
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Controlar un robot por defecto.");
        System.out.println("2. Controlar un robot indicando su zona.");
        System.out.println("3. Controlar un robot indicando su zona y orientación.");
        System.out.println("4. Controlar un robot indicando su zona, orientación y coordenada inicial.");
        System.out.println("5. Ejecutar comando.");
        System.out.println("0. Salir.");
    }

    public static int elegirOpcion() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            System.out.print("Elige una opción (0-5): ");
            opcion = Entrada.entero();
        } while (opcion < 0 || opcion > 5);
        return opcion;
    }

    public static Zona elegirZona() {
        Zona zona = null;
        do {
            try {
                System.out.print("Introduce el ancho de la zona: ");
                int ancho = scanner.nextInt();
                System.out.print("Introduce el alto de la zona: ");
                int alto = scanner.nextInt();
                zona = new Zona(ancho, alto);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (zona == null);
        return zona;
    }

    public static void mostrarMenuOrientacion() {
        System.out.println("\n--- ORIENTACIONES ---");
        Orientacion[] orientaciones = Orientacion.values();
        for (int i = 0; i < orientaciones.length; i++) {
            System.out.println((i + 1) + ". " + orientaciones[i]);
        }
    }

    public static Orientacion elegirOrientacion() {
        Orientacion[] orientaciones = Orientacion.values();
        int opcion;
        do {
            mostrarMenuOrientacion();
            System.out.print("Elige una orientación (1-" + orientaciones.length + "): ");
            opcion = scanner.nextInt();
        } while (opcion < 1 || opcion > orientaciones.length);
        return orientaciones[opcion - 1];
    }

    public static Coordenada elegirCoordenada() {
        System.out.print("Introduce la componente X: ");
        int x = scanner.nextInt();
        System.out.print("Introduce la componente Y: ");
        int y = scanner.nextInt();
        return new Coordenada(x, y);
    }

    public static char elegirComando() {
        System.out.print("Elige el comando a ejecutar (A: Avanzar, D: Derecha, I: Izquierda): ");
        return scanner.next().charAt(0);
    }

    public static void mostrarRobot(ControladorRobot controladorRobot) {
        if (controladorRobot == null) {
            System.out.println("Aún no se ha creado ningún robot para controlar.");
        } else {
            System.out.println(controladorRobot.getRobot());
        }
    }

    public static void despedirse() {
        System.out.println("¡Hasta luego!");
    }
}
