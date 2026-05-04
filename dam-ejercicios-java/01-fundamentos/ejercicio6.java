
import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un numero entre 0 y 20 ");
        int numero = sc.nextInt();
        if(numero < 0 || numero > 20 ){
            System.out.println("Numero no valido , ejecuta otra vez el programa");

        }else {
            for(int i =1; i <= numero; i++){

                for (int j = 1; j <= i; j++){
                    System.out.print(i);

                }
            System.out.println();                
            }
        }

       
        
    }
}
