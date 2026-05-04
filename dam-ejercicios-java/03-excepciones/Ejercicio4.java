import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] array = new double[5];
        int i = 0;
        System.out.println("Dame 5 valores decimales:");

        while (i < 5) {
            try {
                System.out.print("Valor para la posición [" + i + "]: ");
                array[i] = teclado.nextDouble();
                i++;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número válido.");
                teclado.nextLine(); // limpiar buffer
            }
        }

        System.out.println("Vector completo: " + Arrays.toString(array));
        teclado.close();
    }
}
