package Taller_9.persona_empleado;

public class PruebaEmpleado {
    public static void main(String[] args) {
        Persona persona1 = new Persona();
        persona1.mostrarDetalles();
        
        System.out.println("*--------------------------------*");

        Empleado emp1 = new Empleado("Carlos", 30, "Ventas");
        emp1.mostrarDetalles();


    }
}
