public class main_poo3 {
    public static void main(String[] args) {
        Rectangulo r1 = new Rectangulo(0, 0, 5, 5);
        Rectangulo r2 = new Rectangulo(7, 9, 2, 3);

        System.out.println("r1: " + r1);
        System.out.println("Perímetro r1: " + r1.perimetro());
        System.out.println("Área r1: " + r1.area());

        System.out.println("\nr2: " + r2);
        System.out.println("Perímetro r2: " + r2.perimetro());
        System.out.println("Área r2: " + r2.area());
    }
}
