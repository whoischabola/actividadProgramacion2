package articulos; // Se crea un paquete de articulos y dentro añadimos
// las siguientes clases: articulo, libro, pelicula, album de musica y videojuego.

public class Articulo { // La clase articulo y sus corresppndientes atributos
    private String titulo;
    private int anyoLanzamiento;
    private double precioPorDia;
// Constructores completo y vacio
    public Articulo(String titulo, int anyoLanzamiento, double precioPorDia) {
        this.titulo = titulo;
        this.anyoLanzamiento = anyoLanzamiento;
        this.precioPorDia = precioPorDia;


    }
// Getters y setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnyoLanzamiento() {
        return anyoLanzamiento;
    }

    public void setAnyoLanzamiento(int anyoLanzamiento) {
        this.anyoLanzamiento = anyoLanzamiento;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public Articulo() {

        }
        // Formula para calcular el precio total para un numero determinado de articulos
    // segun el numero de dias.
    public double calcularPrecio(int numArticulos, int dias) {
        return (this.precioPorDia * numArticulos) * dias;

    }
    // toString
    @Override
    public String toString() {
        return "[Articulo]" + this.titulo + " por " +  (this.precioPorDia) + "€/dia";


    }
}
