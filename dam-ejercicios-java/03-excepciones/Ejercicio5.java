
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
       
        Random random = new Random();
        int n = random.nextInt(100) + 1 ;
        int [] vector = new int [n];
        Scanner teclado =  new Scanner(System.in);

        for (int i = 0; i < n; i++) {
            vector[i] = random.nextInt(10) + 1 ;
            
        }
        System.out.println("Se ha creado un vector de tamaño " + n);
        int posicion = 0 ;
        

        while (true) {
            try {
                System.out.print("Posición a consultar: ");
                posicion = teclado.nextInt();

                // Condición de salida
                if (posicion < 0) {
                    break;
                }

                // Acceso al vector
                System.out.println("El valor en la posición " + posicion + " es: " + vector[posicion]);

            } catch (ArrayIndexOutOfBoundsException e) {
                // Error: la posición no existe (ej. mayor a N o negativa no controlada)
                System.out.println("Error: La posición " + posicion + " no existe. El rango es de 0 a " + (n - 1));
            } catch (InputMismatchException e) {
                // Error: el usuario introdujo una letra o símbolo
                System.out.println("Error: Debes introducir un número entero válido.");
                teclado.next(); // Limpiar el buffer del scanner para evitar bucle infinito
            } catch (Exception e) {
                // Cualquier otro error inesperado
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
        

    }
}
