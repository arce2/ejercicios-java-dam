import java.util.Scanner;

public class funciones4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero ");
        int a = sc.nextInt();
        System.out.println("El numero tiene un valor " + dimesigno(a));
        sc.close();
    }

    // Devuelve -1 si negativo, 0 si cero, 1 si positivo
    public static int dimesigno(int a) {
        if (a < 0) {
            return -1;
        } else if (a == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
