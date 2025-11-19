import controller.PersonaController;
import model.Persona;
import view.ShowConsole;


public class App {
    public static void main(String[] args) throws Exception {
        ShowConsole vista = new ShowConsole(); 
        PersonaController pController = new PersonaController(vista,null);
        
        pController.ingresarPersona();
        int objetivo=pController.edadBuscada();
        int resultado=pController.busqueda(objetivo);

        pController.mostrarResultado(objetivo,resultado);
}
}
