package view;

import java.util.Scanner;

import model.Persona;

public class ShowConsole {
    Scanner scanner = new Scanner(System.in);

    public void mostrarmensaje(String msg) {
        System.out.println(msg);
    }

    public int numPers() {
        System.out.println("Ingrese la cantidad de personas que desea listar: ");
        int cantPers = scanner.nextInt();
        return cantPers;
    }

    public void mostrarEdades(Persona[] personas) {
        for (int i = 0; i < personas.length; i++) {
            System.out.print(personas[i].getEdad());
            if (i < personas.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }


    public void resultado(Persona[] persona,int resultado, int objetivo) {
        if (resultado != -1) {
            System.out.println("La persona con la edad " + objetivo + " es " + persona[resultado].getNombre());
        } else {
            System.out.println("No se encontró ninguna persona con esa edad.");
        }
    }
}
