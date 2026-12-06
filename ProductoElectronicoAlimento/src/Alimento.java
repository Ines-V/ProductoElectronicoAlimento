import java.time.LocalDate;

public class Alimento extends Producto{
    private LocalDate fechaCaducidad;

    //Constructor
    public Alimento(String nombre, double precio, int cantidad, LocalDate fechaCaducidad) {
        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    //Getter y Setter
    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        if (fechaCaducidad==null){
            throw new IllegalArgumentException("La fecha de caducidad no puede ser nula.");
        }
        this.fechaCaducidad = fechaCaducidad;
    }

    //Metodo Mostrar INformacion


    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
    }

    //toString
    @Override
    public String toString() {
        return "Alimento{" +
                "fechaCaducidad=" + fechaCaducidad +
                '}';
    }
}
