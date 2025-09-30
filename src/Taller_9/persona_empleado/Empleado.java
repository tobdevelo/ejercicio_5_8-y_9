package Taller_9.persona_empleado;

public class Empleado extends Persona {
    private String departamento;

    public Empleado() {
        super();
        this.departamento = "desconocido";
    }

    public Empleado(String nombre, int edad, String departamento) {
        super(nombre, edad);
        this.departamento = departamento;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("****** Datos del empleado *******");
        super.mostrarDetalles();
        System.out.println("Departamento: " + departamento);
    }
    
}
