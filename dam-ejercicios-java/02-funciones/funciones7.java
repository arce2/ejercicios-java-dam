import java.util.Scanner;

public class funciones7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el ancho de un rectangulo ");
        double ancho = sc.nextDouble();
        System.out.println("Dime el alto de un rectangulo");
        double alto = sc.nextDouble();

        System.out.println("El perimetro es " + perimetroRectangulo(ancho, alto) + " Y el area es " + areaRectangulo(ancho, alto) );
    }
    public static double perimetroRectangulo(double ancho , double alto) {
        double multiplicacion = 2*(ancho + alto);
        return multiplicacion;
        
    }
    public static double areaRectangulo(double ancho , double alto) {
        double multiplicacion = ancho * alto;
        return multiplicacion;
        
    }
}
