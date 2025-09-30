package Taller_8.vehiculo_coche;
public class PruebaVehiculoCoche {
    public static void main(String[] args) throws Exception {
        // Crear una instancia de Vehiculo
        Vehiculo vehiculo1 = new Vehiculo("Toyota", 180.0);
        vehiculo1.mostrarInfo();

        System.out.println(); // Linea en blanco para separar la salida

        // Crear una instancia de Coche
        Coche coche1 = new Coche("Honda", 200.0, 4);
        coche1.mostrarInfo();
    }
}
