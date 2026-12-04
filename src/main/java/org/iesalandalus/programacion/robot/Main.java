package org.iesalandalus.programacion.robot;

import org.iesalandalus.programacion.robot.modelo.*;
import org.iesalandalus.programacion.robot.vista.Consola;

public class Main {
    private static ControladorRobot controladorRobot;

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = Consola.elegirOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != 0);
        Consola.despedirse();
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> controlarRobotDefecto();
            case 2 -> controlarRobotZona();
            case 3 -> controlarRobotZonaOrientacion();
            case 4 -> controlarRobotZonaOrientacionCoordenada();
            case 5 -> ejecutarComando();
        }
    }

    private static void controlarRobotDefecto() {
        controladorRobot = new ControladorRobot(new Robot());
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZona() {
        Zona zona = Consola.elegirZona();
        controladorRobot = new ControladorRobot(new Robot(zona));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacion() {
        Zona zona = Consola.elegirZona();
        Orientacion orientacion = Consola.elegirOrientacion();
        controladorRobot = new ControladorRobot(new Robot(zona, orientacion));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacionCoordenada() {
        try {
            Zona zona = Consola.elegirZona();
            Orientacion orientacion = Consola.elegirOrientacion();
            Coordenada coordenada = Consola.elegirCoordenada();
            controladorRobot = new ControladorRobot(new Robot(zona, orientacion, coordenada));
            Consola.mostrarRobot(controladorRobot);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ejecutarComando() {
        if (controladorRobot == null) {
            Consola.mostrarRobot(null);
            return;
        }
        try {
            char comando = Consola.elegirComando();
            controladorRobot.ejecutar(comando);
            Consola.mostrarRobot(controladorRobot);
        } catch (RobotExcepcion e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
