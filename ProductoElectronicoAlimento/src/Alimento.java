import java.time.LocalDate;

public class Alimento extends Producto{
    private LocalDate fechaCaducidad;

    //Constructor
    public Alimento(int cantidad, double precio, String nombre, LocalDate fechaCaducidad) {
        super(cantidad, precio, nombre);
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

    //toString
    @Override
    public String toString() {
        return "Alimento{" +
                "fechaCaducidad=" + fechaCaducidad +
                '}';
    }
}
