package controller;

import java.util.Scanner;

import model.Persona;
import view.ShowConsole;

public class PersonaController {
    private ShowConsole vista;
    private Persona[] persona;

    Scanner scanner = new Scanner(System.in);

    public PersonaController() {
    }

    public PersonaController(ShowConsole vista, Persona[] persona) {
        this.vista = vista;
        this.persona = persona;
    }

    public ShowConsole getVista() {
        return vista;
    }

    public void setVista(ShowConsole vista) {
        this.vista = vista;
    }

    public Persona[] getPersona() {
        return persona;
    }

    public void setPersona(Persona[] persona) {
        this.persona = persona;
    }

    public Persona[] ingresarPersona() {
        MetodoOrdenamiento sort = new MetodoOrdenamiento();
        int cantidad = vista.numPers();
        persona = new Persona[cantidad];
        for (int i = 0; i < cantidad; i++) {
            vista.mostrarmensaje("Ingrese Persona: ");
            vista.mostrarmensaje("Nombre: ");
            String nombre = scanner.nextLine();
            vista.mostrarmensaje("Edad");
            int edad = scanner.nextInt();
            scanner.nextLine();
            persona[i] = new Persona(nombre, edad);
        }
        sort.sort(persona);
        vista.mostrarEdades(persona);
        return persona;
    }

    public int busqueda(int objetivo) {
        BusquedaBinaria bBinaria = new BusquedaBinaria();
        int res = bBinaria.busquedaBinariaRecursiva(persona, objetivo, 0, persona.length - 1);
        return res;
    }

    public int edadBuscada() {
        vista.mostrarmensaje("Edad de la persona buscada: ");
        int objetivo = scanner.nextInt();
        return objetivo;
    }

    public void mostrarResultado(int objetivo, int resultado) {
        vista.resultado(persona, resultado, objetivo);
        }



}
