package Taller_8.persona_estudiante;
public class ClasePruebaPersona {
    public static void main(String[] args) throws Exception {
      
        // Crear una instancia de Estudiante
        Estudiante estudiante1 = new Estudiante("Ana", 20, 12345);
        System.out.println("Informacion del Estudiante:");
        estudiante1.mostrarInfo();
    }
}