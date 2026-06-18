
package principal;
import java.util.ArrayList;

import hija.Docente;
import hija.EstudianteHija;
import padre.Persona;

public class MainCaso4 {


    public static void main(String[] args) { 

        // Colección polimórfica (ArrayList que almacena objetos de distintas clases hijas bajo el tipo Padre) 

        ArrayList<Persona> listaPersonas = new ArrayList<>(); 

        listaPersonas.add(new EstudianteHija("Renato Zavala", "74839201", "U2026102")); 

        listaPersonas.add(new Docente("Martin Torres", "09213847", "Arquitectura de Software")); 

  
        // Demostración del Polimorfismo en acción 

        for (Persona p : listaPersonas) { 

            p.mostrarRol(); // Se ejecuta un método diferente dependiendo del objeto real en memoria 

        } 

    } 

}
