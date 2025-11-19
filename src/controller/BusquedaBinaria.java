package controller;

import model.Persona;

public class BusquedaBinaria {
    public int busquedaBinariaRecursiva(Persona[] personas, int edadBuscada, int bajo, int alto) {
        if (bajo > alto) {
            return -1;
        }

        int centro = bajo + (alto - bajo) / 2;
        int valorCentro = personas[centro].getEdad();

        System.out.print("bajo=" + bajo + " ");
        System.out.print("alto=" + alto + " ");
        System.out.print("centro=" + centro + " ");
        System.out.print("valorCentro=" + valorCentro + " --> ");

        if (valorCentro == edadBuscada) {
            while (centro > 0 && personas[centro - 1].getEdad() == edadBuscada) {
                centro--;
            }
            System.out.println("ENCONTRADO");
            return centro;
        } else if (valorCentro < edadBuscada) {
            System.out.println("DERECHA");
            return busquedaBinariaRecursiva(personas, edadBuscada, centro + 1, alto);
        } else {
            System.out.println("IZQUIERDA");
            return busquedaBinariaRecursiva(personas, edadBuscada, bajo, centro - 1);
        }
    }
}
