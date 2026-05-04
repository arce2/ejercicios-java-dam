public class Rectangulo {
    private int x1, y1, x2, y2;

    public Rectangulo(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public Rectangulo() {}

    public int getAncho() { return Math.abs(x2 - x1); }
    public int getAlto()  { return Math.abs(y2 - y1); }

    public int perimetro() {
        return 2 * (getAncho() + getAlto());
    }

    public int area() {
        return getAncho() * getAlto();
    }

    @Override
    public String toString() {
        return "Rectangulo[(" + x1 + "," + y1 + ") → (" + x2 + "," + y2 + ")] "
             + "| Ancho=" + getAncho() + " Alto=" + getAlto();
    }
}
