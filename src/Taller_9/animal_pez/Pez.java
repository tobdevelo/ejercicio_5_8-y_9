package Taller_9.animal_pez;
public class Pez extends Animal {
    private String tipoDeAgua;
    
    public Pez() {
        super();
        this.tipoDeAgua = "desconocida";
    }
    public Pez(String especie, String tipoDeAgua) {
        super(especie);
        this.tipoDeAgua = tipoDeAgua;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("****** Datos del pez *******");
        super.mostrarDetalles();
        System.out.println("Tipo de agua: " + tipoDeAgua);
    }
    
}
