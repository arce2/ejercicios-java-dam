
import java.util.Scanner;

public class funciones {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Dime el primer numero de la multiplicacion");
    int num1 = sc.nextInt();
    System.out.println("Dime el segundo numero de la multiplicacion");
    int num2 = sc.nextInt();

    System.out.println("el resultado de la multiplicacion es "  + multiplica(num1, num2));
     
  }
   public static double multiplica(double a , double b ){
         double multiplica = ( a * b );

         return  multiplica;
      }
}
