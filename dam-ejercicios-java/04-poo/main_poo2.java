import java.util.Scanner;

public class main_poo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Persona 1 ===");
        System.out.print("DNI: ");
        String dni = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        Persona p1 = new Persona(dni, nombre, apellidos, edad);
        System.out.println("Resultado: " + p1);

        System.out.println("\n=== Persona 2 ===");
        System.out.print("DNI: ");
        String dni2 = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre2 = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos2 = sc.nextLine();
        System.out.print("Edad: ");
        int edad2 = sc.nextInt();

        Persona p2 = new Persona(dni2, nombre2, apellidos2, edad2);
        System.out.println("Resultado: " + p2);

        sc.close();
    }
}
