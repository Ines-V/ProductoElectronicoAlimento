public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    //Constructor


    public Producto(String nombre, double precio, int cantidad) {
        setNombre(nombre);
        setPrecio(precio);
        setCantidad(cantidad);
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad<0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativo.");
        }
            this.cantidad = cantidad;
    }

    //Metodo para calcular el valor total
    public double calcularValorTotal(){
        return precio*cantidad;
    }

    //Mostrar Información
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total: " + calcularValorTotal());
    }

    //toString
    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", cantidad=" + cantidad +
                '}';
    }
}
