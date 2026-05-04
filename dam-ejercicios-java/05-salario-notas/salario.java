import java.util.Scanner;

public class salario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe las horas trabajadas: ");
        int horas = sc.nextInt();

        double tarifaBase = 14.2;
        double pago;

        if (horas <= 35) {
            pago = tarifaBase * horas;
            System.out.printf("Horas normales: %d h × %.2f€/h = %.2f€%n", horas, tarifaBase, pago);
        } else {
            double pagoNormal = tarifaBase * 35;
            double horasExtra = horas - 35;
            double pagoExtra = horasExtra * tarifaBase * 1.5;
            pago = pagoNormal + pagoExtra;
            System.out.printf("Horas normales (35h): %.2f€%n", pagoNormal);
            System.out.printf("Horas extra (%dh × 1.5): %.2f€%n", (int) horasExtra, pagoExtra);
            System.out.printf("Total: %.2f€%n", pago);

            if (pago > 500) {
                System.out.println("Bonus conseguido: supera los 500€");
            }
        }

        sc.close();
    }
}
