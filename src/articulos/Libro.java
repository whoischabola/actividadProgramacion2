package articulos;
// Creamos la clase Libro que hereda los atributos de la clase Articulo y aparte se creana tributos propios de su clase
public class Libro extends Articulo {
    private String autor;
    private int numPaginas;
    // Se representan los distintos valores que puede tomar el atributo
    public enum genero {MISTERIO, ROMANCE, TERROR, ACCION, HISTORIA, FANTASIA}
    private genero genero;
// Constructores completo y vacio
    public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numPaginas, genero genero) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.genero = genero;
    }

    public Libro(String autor, int numPaginas, genero genero) {
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.genero = genero;
    }

    public Libro() {
    }

    public Libro(String titulo, int anyoLanzamiento, double precioPorDia) {
        super(titulo, anyoLanzamiento, precioPorDia);


    }
// Creamos un constructor completo aparte pero en el atributo de numero de paginas declaramos su valor en 100
    public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.autor = autor;
        this.numPaginas = 100;
        this.genero = genero;
    }
// Getters y setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public genero getGenero() {
        return genero;
    }

    public void setGenero(genero genero) {
        this.genero = genero;
    }

   // Metodo que declara si el libro es largo o no (devolviendo true o false en cada caso) siguiendo un numero de paginas concreto.
    public boolean esLargo() {
        return this.numPaginas > 200;
    }

    // toString
    @Override
    public String toString() {
        return "[Libro]" + this.getTitulo() + ", de " + this.autor + "(" + this.getPrecioPorDia() + "€/dia)";
    }
}
