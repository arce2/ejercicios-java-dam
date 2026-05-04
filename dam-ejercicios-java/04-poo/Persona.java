public class Persona {
    private String dni;
    private String nombre;
    private String apellidos;
    private int edad;

    public Persona(String dni, String nombre, String apellidos, int edad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public int getEdad() { return edad; }

    public String mayoredad() {
        return (edad >= 18) ? "mayor de edad" : "menor de edad";
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " (DNI: " + dni + ") — " + mayoredad();
    }
}
