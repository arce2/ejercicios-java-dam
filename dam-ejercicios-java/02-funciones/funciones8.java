import java.util.Scanner;

public class funciones8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un valor entero ");
        int valor = sc.nextInt();

        System.out.println("El sumatorio es " + suma1an(valor));
        System.out.println("El producto es " + producto1an(valor));
        System.out.println("El valor intermedio es " + intermedio1an(valor));
        sc.close();
    }

    public static int suma1an(int n) {
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma += i;
        }
        return suma;
    }

    public static int producto1an(int n) {
        int producto = 1;
        for (int i = 1; i <= n; i++) {
            producto *= i;
        }
        return producto;
    }

    // Devuelve el valor central entre 1 y n
    public static double intermedio1an(int n) {
        return (1 + n) / 2.0;
    }
}
