package Taller_8.empleado_gerente;

public class ClasePruebaEmpleado {
    public static void main(String[] args) throws Exception {
        // Crear una instancia de Empleado
        Empleado empleado1 = new Empleado();
        System.out.println("Detalles del Empleado:");
        empleado1.mostrarDetalles();

        System.out.println();

        // Crear una instancia de Gerente
        Gerente gerente1 = new Gerente("Maria", 5000000.0, "Ventas");
        System.out.println("Detalles del Gerente:");
        gerente1.mostrarDetalles();
    }
}
