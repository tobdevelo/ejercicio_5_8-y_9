package Taller_9.persona_empleado;

public class Persona {
    protected String nombre;
    protected int edad;

    public Persona() {
        this.nombre = "Desconocido";
        this.edad = 0;
    }
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
    }
}
