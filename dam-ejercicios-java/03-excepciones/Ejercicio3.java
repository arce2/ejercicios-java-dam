import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double [] array= new double[5];
        int indice = 0;

        System.out.println("Introduce 5 numeros decimales");

        while (indice < 5) {
            try {
                System.out.println("Valor [" + (indice + 1 ) + "]: ");
                array[indice] = teclado.nextDouble();

                indice++;

            } catch ( InputMismatchException e) {
                System.out.println("Error");
                teclado.nextLine();
            }

            
        }
        System.out.println("ARRAY completado con exito");
        for(double num : array){
            System.out.println(num + "");
        }
    }
}
