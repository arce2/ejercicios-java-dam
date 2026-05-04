
import java.util.Scanner;

public class ejercicios7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un numero");
        int numero = sc.nextInt();

        System.out.println("Dime otro numero mayor que el anterior ");
        int mayor = sc.nextInt();

        int contadorPares =  0;

        for (int i = numero; i <= mayor; i++){
            if(i % 2 == 0){
                contadorPares++;

            }
            System.out.println(i);
        }

            
            System.out.println(" Cantidad de numero pares " + contadorPares);


    }
}
