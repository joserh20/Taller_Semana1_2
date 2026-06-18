package padre;

public abstract class Persona {

	  // Atributos protegidos para que las clases hijas los hereden directamente 

    protected String nombre; 

    protected String dni; 

  

    public Persona(String nombre, String dni) { 

        this.nombre = nombre; 

        this.dni = dni; 

    } 

  

    // Método abstracto: obliga a cada clase hija a implementar su propio comportamiento 

    public abstract void mostrarRol();

}
