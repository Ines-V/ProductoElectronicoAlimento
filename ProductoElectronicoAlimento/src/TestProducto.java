import java.time.LocalDate;

public class TestProducto {
    public static void main(String[] args) {
        try{
            Electronico electronico1=new Electronico("Nevera",50.5,1,3);
            electronico1.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("/////");

        try {
            Alimento pan=new Alimento("Pan integral", 0.45,3, LocalDate.of(2026,12,31));
            pan.mostrarInformacion();
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        }

        System.out.println("/////");

        try{
            Electronico productoError=new Electronico("Nevera",-49.99,1,2);
            productoError.mostrarInformacion();
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
