package Taller_8.empleado_gerente;

public class Empleado {
    private String nombre;
    private double salario;

    public Empleado() {
        this.nombre = "Desconocido";
        this.salario = 0.0;
    }   
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: $" + salario);
    }
    
}
