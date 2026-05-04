import java.util.Scanner;

public class funciones2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime tu edad");
        int num = sc.nextInt();
        System.out.println("Es mayor de edad ? "  + edad(num));
        
    }
    public static boolean edad (int a ) {
      if(a >= 18){
        return true;
        
      }else{
        return false;
      }
    }
}
