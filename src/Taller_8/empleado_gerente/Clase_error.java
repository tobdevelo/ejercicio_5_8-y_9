package Taller_8.empleado_gerente;

public class Clase_error extends Empleado {
    public static void main(String[] args) {
        Empleado emp = new Empleado("Juan", 3000.0););
        System.out.println("Nombre: " + emp.nombre); // Error: nombre es privado
    }
    
}
