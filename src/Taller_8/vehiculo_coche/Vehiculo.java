package Taller_8.vehiculo_coche;

public class Vehiculo {
    protected String marca;
    protected double velocidadMaxima;

public Vehiculo() {
    this.marca = "desconocida";
    this.velocidadMaxima = 60.0 ;
}
public Vehiculo(String marca, double velocidadMaxima) {
    this.marca = marca;
    this.velocidadMaxima = velocidadMaxima;
}
//metodo para mostrar la informacion del vehiculo    
public void mostrarInfo() {
    System.out.println("Informacion del Vehiculo:");
    System.out.println("Marca: " + marca);
    System.out.println("Velocidad Maxima: " + velocidadMaxima + " km/h");
}
}
