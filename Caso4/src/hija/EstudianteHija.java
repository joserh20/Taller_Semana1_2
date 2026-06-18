package hija;

import padre.Persona;

public class EstudianteHija extends Persona{

    private String codigoMatricula; 

    // Uso de super() para invocar al constructor de la clase Padre 

    public EstudianteHija(String nombre, String dni, String codigoMatricula) { 

        super(nombre, dni); // Primera instrucción obligatoria 

        this.codigoMatricula = codigoMatricula; 

    } 
  
    // Polimorfismo por Sobreescritura (@Override) 

    @Override 
    public void mostrarRol() { 

        System.out.println("ROL: Estudiante | Nombre: " + nombre + " | DNI: " + dni + " | Código: " + codigoMatricula); 

    }
}
