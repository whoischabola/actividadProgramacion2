package articulos;
// Creamos la clase Pelicula que hereda los atributos de articulo y tambien creamos unos atributos especificos para esta clase
public class Pelicula extends Articulo {
    private String director;
    private int duracion;

    // Coonstructores completo y vacio
    public Pelicula(String titulo, int anyoLanzamiento, double precioPorDia, String director, int duracion) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.director = director;
        this.duracion = duracion;
    }

    public Pelicula(String director, int duracion) {
        this.director = director;
        this.duracion = duracion;
    }

    public Pelicula() {
    }

    public Pelicula(String titulo, int anyoLanzamiento, double precioPorDia) {
        super(titulo, anyoLanzamiento, precioPorDia);


    }
// Getters y setters
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

   // Metodo que muestra por consola la duración de la película en formato horas y minutos
    public void getDuracionHorasYMinutos() {
        int horas = this.duracion / 60;
        int minutos = this.duracion % 60;
        System.out.println("horas: " + horas + " minutos: " + minutos);


        }
        // Metodo que devuelve la duración de la película en segundos
    public int getDuracionSegundos() {
        return this.duracion * 3600;
    }

   // toString
    @Override
    public String toString() {
        return "[Pelicula]" + this.getTitulo() + "de" + this.director + (this.getPrecioPorDia() + "€/dia");
    }
}
