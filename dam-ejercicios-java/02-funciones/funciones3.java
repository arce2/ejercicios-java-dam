
import java.util.Scanner;

public class funciones3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un numero ");
        int a = sc.nextInt();
        System.out.println("Dime el segundo numero ");
        int b = sc.nextInt();
        System.out.println("El numero mas pequeño es " + minimo(a, b));
        
    }
    public static int minimo (int a , int b ) {
        if(a < b ){
            return a;
        }else{
            return b;
        }
        
    }
}
