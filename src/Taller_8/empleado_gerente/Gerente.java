package Taller_8.empleado_gerente;

public class Gerente extends Empleado {
    private String departamento;

    public Gerente() {
        super(); // Llama al constructor de la clase base Empleado
        this.departamento = "General";
    }

    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario); // Llama al constructor de la clase base Empleado
        this.departamento = departamento;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Llama al metodo mostrarDetalles de la clase base Empleado
        System.out.println("Departamento: " + departamento);
    }
    
}
