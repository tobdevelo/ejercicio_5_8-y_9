package Taller_9.animal_pez;

public class Animal {
    protected String especie;

    public Animal() {
        this.especie = "desconocida";
    }
    public Animal(String especie) {
        this.especie = especie;
    }
    public void mostrarDetalles() {
        System.out.println("Especie: " + especie);
    }
    
}
