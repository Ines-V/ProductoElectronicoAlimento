import java.time.LocalDate;

public class TestProducto {
    public static void main(String[] args) {
        Electronico electronico1=new Electronico(2, 29.99, "Producto1", 2);
        Alimento pan=new Alimento(2,0.45,"Pan integral", LocalDate.of(2026,12,30));

        electronico1.mostrarInformacion();
        System.out.println("/////");
        pan.mostrarInformacion();
    }
}
