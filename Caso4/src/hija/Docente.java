package hija;

import padre.Persona;

public class Docente extends Persona{

    private String especialidad; 

    

    public Docente(String nombre, String dni, String especialidad) { 

        super(nombre, dni); 

        this.especialidad = especialidad; 

    } 

  

    // Polimorfismo por Sobreescritura (@Override) 

    @Override 

    public void mostrarRol() { 

        System.out.println("ROL: Docente    | Nombre: " + nombre + " | DNI: " + dni + " | Especialidad: " + especialidad); 

    } 

}
