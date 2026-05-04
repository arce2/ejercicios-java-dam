import java.util.ArrayList;

public class Ejercicio1 {
    public static void main(String[] args) {

        Producto p1 = new Producto("frenos", 2);
        Producto p2 = new Producto("llantas", 4);
        Producto p3 = new Producto("volante", 1);
        Producto p4 = new Producto("capo", 0);
        Producto p5 = new Producto("embrague", 3);
        Producto p6 = new Producto("cinturon", 7);

        ArrayList<Producto> lista = new ArrayList<>();
        lista.add(p1);
        lista.add(p2);
        lista.add(p3);
        lista.add(p4);
        lista.add(p5);

        System.out.println("=== Lista inicial ===");
        for (Producto p : lista) {
            System.out.println(p.getNombre() + ": " + p.getCantidad());
        }

        lista.remove(p1);
        lista.remove(p2);
        lista.add(2, p6);

        System.out.println("\n=== Lista modificada ===");
        for (Producto p : lista) {
            System.out.println(p.getNombre() + ": " + p.getCantidad());
        }
    }
}
