import java.util.Scanner;

public class funciones6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for(int i = 1; i  <= 5 ; i++){
            System.out.println("INtroduce el precio sin iva numero " + i);
            double precio = sc.nextDouble();

            System.out.println("El precio numero" + i + "contado el iva es " + precioIva(precio));
        }
        
    }

    public static double precioIva(double precio) {
        double iva = (precio * 21 ) / 100;
        double precioconiva = iva + precio;
        return precioconiva;
        
    }
    
}
