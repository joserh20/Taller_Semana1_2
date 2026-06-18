package caso1;

public class Estudiante {
	// Atributos privados (Encapsulamiento)
    private String nombre;
    private int edad;
    private String carrera;

    // Constructor para inicializar los atributos
    public Estudiante(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    // Métodos de acceso Público (Getters y Setters)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    // Método para mostrar la información del estudiante
    public void mostrarDatos() {
        System.out.println("Estudiante: [Nombre: " + nombre + ", Edad: " + edad + ", Carrera: " + carrera + "]");
    }
}


