package Taller_8.persona_estudiante;

public class Estudiante extends Persona {
        private int matricula;

    public Estudiante() {
        super(); // Llama al constructor de la clase base Persona
        this.matricula = 0000;
    }

    public Estudiante(String nombre, int edad, int matricula) {
        super(nombre, edad); // Llama al constructor de la clase base Persona
        this.matricula = matricula;
    }

    @Override //sobrescribe el metodo mostrarInfo de la clase base Persona
    public void mostrarInfo() {
        super.mostrarInfo(); // Llama al metodo mostrarInfo de la clase base Persona
        System.out.println("Numero de matricula: " + matricula);
        
    }
    
}
