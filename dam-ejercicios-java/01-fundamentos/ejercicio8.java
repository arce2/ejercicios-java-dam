
import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un numero ");
        int numero = sc.nextInt();

        for(int i = 1; i <= numero; i++){
            //imprimir los espacios de la estructura 
            for( int espacios = 1 ; espacios <= numero - i; espacios++){
                System.out.print(" ");
                
            }

                //imprimir asteristos 

                for (int ast = 1; ast <= (2 * i - 1); ast++){
                    System.out.print("*");
                }
                System.out.println();

        }

            


        


    }
}
