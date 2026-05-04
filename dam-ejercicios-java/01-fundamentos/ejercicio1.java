
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un numero");
        int numero = sc.nextInt();

        int contador = 0; 

        for(int i =  0 ; i <= numero; i++){
            if (i % 3 == 0) {
                contador++;

                
            }

        }
        System.out.println("los multiplos de 3 son " +  contador);


    }
}