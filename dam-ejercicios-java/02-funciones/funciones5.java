
import java.util.Scanner;

public class funciones5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el valor en millas ");
        double millas = sc.nextDouble();

        System.out.println("Tu valor en kilometros es " + millas(millas));

        
    }
    public static double millas (double millas  ) {
        double Kilometros = 1.60934;
        double resultado= Kilometros * millas;
        return resultado;
        
    }
}
