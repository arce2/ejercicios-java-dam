public class main_poo1 {
    public static void main(String[] args) {
        Punto p1 = new Punto(5, 0);
        Punto p2 = new Punto(10, 10);
        Punto p3 = new Punto(-3, 7);

        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);

        // Modificar p1
        p1.setX(p1.getX() + 5);
        p1.setY(p1.getY() * 0);
        System.out.println("p1 modificado: " + p1);

        // Modificar p2
        p2.setX(p2.getX() * 10);
        p2.setY(p2.getY() / 10);
        System.out.println("p2 modificado: " + p2);

        // Modificar p3
        p3.setX(p3.getX() + (-3));
        p3.setY(p3.getY() / 7);
        System.out.println("p3 modificado: " + p3);
    }
}
