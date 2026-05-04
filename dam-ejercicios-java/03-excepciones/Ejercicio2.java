import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Introduce el valor A: ");
            int A = sc.nextInt();

            System.out.print("Introduce el valor B: ");
            int B = sc.nextInt();

            int resultado = A / B;
            System.out.println("Resultado: " + resultado);

        } catch (InputMismatchException e) {
            System.out.println("Error: se esperaba un número entero válido.");
        } catch (ArithmeticException e) {
            System.out.println("Error: división por cero no permitida.");
        } finally {
            sc.close();
        }
    }
    }
