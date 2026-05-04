
import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un numero");
        int numero = sc.nextInt();
        
        if(numero <= 0){
            System.out.println("*");
        }else {
            for (int i = 0; i < numero; i++ )
                System.out.print(" * ");
        }
        System.out.println();
            
        
    }
}
