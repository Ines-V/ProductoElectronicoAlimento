public class Electronico extends Producto{
    private int garantia;

    //Constructor


    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        this.garantia = garantia;
    }

    //Getters y Setters
    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if (garantia<0) {
            throw new IllegalArgumentException("La garantia no puede ser negativa");
        }
        this.garantia = garantia;
    }

    //toString
    @Override
    public String toString() {
        return "Electronico{" +
                "garantia=" + garantia +
                '}';
    }

    //Modificador de Mostrar Informacion de producto.
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Garantía: " + garantia + " meses.");
    }
}
