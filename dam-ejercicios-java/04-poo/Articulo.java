public class Articulo {
    private String nombre;
    private int precio;
    private double iva;
    private double stock;

    public Articulo(String nombre, int precio, double iva, double stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.iva = iva;
        this.stock = stock;
    }

    public Articulo() {}

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public double getIva() { return iva; }
    public double getStock() { return stock; }

    public double precioConIva() {
        return precio * (1 + (iva / 100));
    }

    @Override
    public String toString() {
        return "Artículo: " + nombre
             + " | Precio sin IVA: " + precio + "€"
             + " | Precio con IVA: " + String.format("%.2f", precioConIva()) + "€"
             + " | Stock: " + (int) stock;
    }
}
