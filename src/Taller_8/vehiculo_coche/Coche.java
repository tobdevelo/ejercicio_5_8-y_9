package Taller_8.vehiculo_coche;

public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche() {
        super(); // Llama al constructor de la clase base Vehiculo
        this.numeroPuertas = 4; 
    }

    public Coche(String marca, double velocidadMaxima, int numeroPuertas) {
        super(marca, velocidadMaxima); // Llama al constructor de la clase base Vehiculo
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Llama al metodo mostrarInfo de la clase base Vehiculo
        System.out.println("Numero de Puertas: " + numeroPuertas);
    }
}